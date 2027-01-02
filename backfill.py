#!/usr/bin/env python3
"""
One-time bulk historical backfill script for LeetCode accepted submissions.

Uses LeetCode's GraphQL API (submissionList + submissionDetails) to fetch
previously accepted submissions, retrieve their source code, and save only
missing solutions while preserving all existing files in this repository.

Credentials are read from environment variables (never hardcoded or logged):
  - LEETCODE_SESSION
  - LEETCODE_CSRF_TOKEN

If either variable is missing in an interactive terminal, the script prompts
for it securely using getpass.

Usage (run from the repo root in PowerShell):
  # 1. Preview missing solutions without writing or pushing anything
  python backfill.py --dry-run

  # 2. Fetch missing solutions (all languages) into src/ and push to GitHub
  python backfill.py --push

  # 3. Fetch missing Java solutions only into src/ and push to GitHub
  python backfill.py --languages java --push



NOTE: If LeetCode responds with a Cloudflare/bot-verification challenge page
instead of JSON, the script stops immediately and reports the block clearly.
It does not attempt to bypass any anti-bot or authentication gate.
"""

from __future__ import annotations

import argparse
import datetime as dt
import getpass
import logging
import os
import re
import subprocess
import sys
import time
from pathlib import Path
from typing import Any, Dict, Iterable, List, Optional, Set, Tuple

try:
    import requests
except ImportError:
    print("Error: 'requests' is required. Install it with: pip install requests", file=sys.stderr)
    sys.exit(1)

GRAPHQL_URL = "https://leetcode.com/graphql"

# Matches existing repo folders created by leetcode-export (e.g. "1346-check-if-n-and-its-double-exist")
NUMBERED_FOLDER_RE = re.compile(r"^(?P<num>\d+)-(?P<slug>[a-z0-9-]+)$")
# Matches plain slug folders created by tools like LeetSync / leetcode-sync (e.g. "two-sum")
SLUG_FOLDER_RE = re.compile(r"^[a-z0-9]+(?:-[a-z0-9]+)*$")

IGNORED_DIRS = {".git", ".github", ".idea", ".vscode", "__pycache__", "node_modules"}

LANGUAGE_EXTENSIONS: Dict[str, str] = {
    "bash": "sh",
    "c": "c",
    "cpp": "cpp",
    "csharp": "cs",
    "dart": "dart",
    "elixir": "ex",
    "erlang": "erl",
    "golang": "go",
    "html": "html",
    "java": "java",
    "javascript": "js",
    "kotlin": "kt",
    "mssql": "sql",
    "mysql": "sql",
    "oraclesql": "sql",
    "php": "php",
    "postgresql": "sql",
    "python": "py",
    "python3": "py",
    "pythondata": "py",
    "pythonml": "py",
    "racket": "rkt",
    "ruby": "rb",
    "rust": "rs",
    "scala": "scala",
    "swift": "swift",
    "typescript": "ts",
}

SUBMISSION_LIST_QUERY = """
query submissionList($offset: Int!, $limit: Int!, $lastKey: String) {
  submissionList(offset: $offset, limit: $limit, lastKey: $lastKey) {
    lastKey
    hasNext
    submissions {
      id
      title
      titleSlug
      statusDisplay
      lang
      runtime
      memory
      timestamp
      url
    }
  }
}
"""

SUBMISSION_DETAILS_QUERY = """
query submissionDetails($submissionId: Int!) {
  submissionDetails(submissionId: $submissionId) {
    code
    runtime
    memory
    timestamp
    lang {
      name
      verboseName
    }
    question {
      questionId
      questionFrontendId
      title
      titleSlug
      difficulty
      content
    }
  }
}
"""

STATEMENT_TEMPLATE = (
    '<h1>{question_id} - {title}</h1>'
    '<h2>Difficulty: {difficulty} - '
    '<a href="https://leetcode.com/problems/{title_slug}/">{title_slug}</a></h2>'
    '{content}'
)


class CloudflareOrAuthError(RuntimeError):
    """Raised when LeetCode returns a challenge page, auth error, or non-JSON response."""


def configure_logger() -> logging.Logger:
    logger = logging.getLogger("backfill")
    logger.setLevel(logging.INFO)
    if not logger.handlers:
        handler = logging.StreamHandler(sys.stdout)
        handler.setFormatter(logging.Formatter("[%(levelname)s] %(message)s"))
        logger.addHandler(handler)
    return logger


def sanitize_filename_part(value: str) -> str:
    """Remove characters that are invalid in Windows/POSIX filenames."""
    return re.sub(r'[<>:"/\\|?*]+', "", value).strip()


def format_timestamp(ts: int) -> str:
    """Match existing repo timestamp format: YYYY-MM-DD HH.MM.SS."""
    return dt.datetime.fromtimestamp(ts).strftime("%Y-%m-%d %H.%M.%S")


def format_metric(raw_value: Any, fallback: str) -> str:
    """Normalize runtime/memory strings like '3 ms' -> '3ms'."""
    if isinstance(raw_value, str) and raw_value.strip() and raw_value.strip().upper() != "N/A":
        return raw_value.replace(" ", "").strip()
    return fallback


def language_to_extension(lang: str) -> str:
    key = (lang or "").strip().lower()
    if key in LANGUAGE_EXTENSIONS:
        return LANGUAGE_EXTENSIONS[key]
    return re.sub(r"[^a-z0-9]+", "", key) or "txt"


def ensure_java_util_import(code: str) -> str:
    """Ensure Java source code starts with 'import java.util.*;' (idempotent)."""
    if re.search(r"(?m)^\s*import\s+java\.util\.\*\s*;", code):
        return code
    newline = "\r\n" if "\r\n" in code else "\n"
    pkg_match = re.search(r"(?m)^(\s*package\s+[^;]+;\s*)", code)
    if pkg_match:
        end = pkg_match.end()
        return f"{code[:end]}{newline}{newline}import java.util.*;{newline}{newline}{code[end:].lstrip(chr(13) + chr(10))}"
    return f"import java.util.*;{newline}{newline}{code.lstrip(chr(13) + chr(10))}"


def scan_existing_repo(repo_dir: Path) -> Dict[str, List[Path]]:
    """
    Index all existing problem folders by problem titleSlug.

    Supports both:
      - '{number}-{title-slug}/' (leetcode-export format)
      - '{title-slug}/' (LeetSync / leetcode-sync format)
    """
    slug_to_folders: Dict[str, List[Path]] = {}
    for entry in sorted(repo_dir.iterdir()):
        if not entry.is_dir() or entry.name in IGNORED_DIRS or entry.name.startswith("."):
            continue
        match = NUMBERED_FOLDER_RE.match(entry.name)
        if match:
            slug = match.group("slug")
            slug_to_folders.setdefault(slug, []).append(entry)
        elif SLUG_FOLDER_RE.match(entry.name):
            # Only treat plain slug dirs as problem folders if they contain code/md files
            if any(p.is_file() for p in entry.iterdir()):
                slug_to_folders.setdefault(entry.name, []).append(entry)
    return slug_to_folders


def find_existing_solutions(folders: Iterable[Path], extension: str) -> List[Path]:
    """Return existing solution files with matching extension inside problem folders."""
    ext = f".{extension.lower().lstrip('.')}"
    matches: List[Path] = []
    for folder in folders:
        if not folder.exists():
            continue
        for item in sorted(folder.iterdir()):
            if item.is_file() and item.suffix.lower() == ext:
                matches.append(item)
    return matches


def dedupe_submissions(
    accepted: List[Dict[str, Any]],
    latest_only: bool = True,
    allowed_languages: Optional[Set[str]] = None,
) -> List[Dict[str, Any]]:
    """
    Filter accepted submissions by language and optionally keep only the latest
    accepted submission per (titleSlug, lang).
    """
    filtered = accepted
    if allowed_languages:
        filtered = [
            s for s in filtered if (s.get("lang") or "").strip().lower() in allowed_languages
        ]

    if not latest_only:
        return sorted(filtered, key=lambda s: int(s.get("timestamp", 0)), reverse=True)

    latest_by_key: Dict[Tuple[str, str], Dict[str, Any]] = {}
    for sub in filtered:
        slug = (sub.get("titleSlug") or "").strip()
        lang = (sub.get("lang") or "").strip().lower()
        if not slug:
            continue
        key = (slug, lang)
        ts = int(sub.get("timestamp", 0))
        sub_id = int(sub.get("id", 0))
        existing = latest_by_key.get(key)
        if existing is None or (ts, sub_id) > (int(existing.get("timestamp", 0)), int(existing.get("id", 0))):
            latest_by_key[key] = sub

    return sorted(latest_by_key.values(), key=lambda s: int(s.get("timestamp", 0)), reverse=True)


class LeetCodeGraphQLClient:
    """Minimal LeetCode GraphQL client using user-provided session cookies."""

    def __init__(self, session_cookie: str, csrf_token: str, delay: float = 1.5, timeout: int = 30):
        self.delay = max(0.0, delay)
        self.timeout = timeout
        self.session = requests.Session()
        self.session.cookies.set("LEETCODE_SESSION", session_cookie, domain="leetcode.com")
        self.session.cookies.set("csrftoken", csrf_token, domain="leetcode.com")
        self.session.headers.update(
            {
                "Content-Type": "application/json",
                "Referer": "https://leetcode.com/",
                "Origin": "https://leetcode.com",
                "x-csrftoken": csrf_token,
            }
        )

    def _post_graphql(self, operation_name: str, query: str, variables: Dict[str, Any]) -> Dict[str, Any]:
        payload = {
            "operationName": operation_name,
            "query": query,
            "variables": variables,
        }
        response = self.session.post(GRAPHQL_URL, json=payload, timeout=self.timeout)

        content_type = response.headers.get("Content-Type", "")
        text_sample = (response.text or "")[:300].lower()

        if (
            "challenges.cloudflare.com" in text_sample
            or "cf-mitigated" in {k.lower() for k in response.headers.keys()}
            or "__cf_chl" in (response.text or "")[:2000].lower()
        ):
            raise CloudflareOrAuthError(
                "LeetCode returned a Cloudflare verification challenge instead of JSON "
                f"(HTTP {response.status_code}). Automated requests are blocked right now; "
                "stopping without attempting any bypass."
            )

        if response.status_code in (401, 403):
            raise CloudflareOrAuthError(
                f"Authentication rejected by LeetCode (HTTP {response.status_code}). "
                "Check that LEETCODE_SESSION and LEETCODE_CSRF_TOKEN are valid and not expired."
            )

        if response.status_code != 200:
            raise RuntimeError(f"LeetCode GraphQL HTTP {response.status_code} for {operation_name}")

        if "json" not in content_type.lower():
            raise CloudflareOrAuthError(
                f"Expected JSON from LeetCode GraphQL but got '{content_type or 'unknown'}' "
                f"(HTTP {response.status_code}). Your session cookies may be expired or blocked."
            )

        try:
            data = response.json()
        except ValueError as exc:
            raise CloudflareOrAuthError(
                f"Failed to parse JSON response from LeetCode GraphQL for {operation_name}."
            ) from exc

        if data.get("errors"):
            # Do not print raw request headers/cookies; show only error message text.
            messages = [err.get("message", "Unknown GraphQL error") for err in data["errors"]]
            raise RuntimeError(f"GraphQL error in {operation_name}: {'; '.join(messages)}")

        return data.get("data") or {}

    def fetch_all_accepted_submissions(
        self, page_size: int = 20, logger: Optional[logging.Logger] = None
    ) -> Tuple[List[Dict[str, Any]], int]:
        """
        Paginate through all historical submissions using offset/lastKey/hasNext.

        Returns (accepted_submissions, total_fetched_count).
        """
        offset = 0
        last_key: Optional[str] = None
        seen_ids: Set[str] = set()
        accepted: List[Dict[str, Any]] = []
        total_fetched = 0
        page_num = 0

        while True:
            page_num += 1
            data = self._post_graphql(
                "submissionList",
                SUBMISSION_LIST_QUERY,
                {"offset": offset, "limit": page_size, "lastKey": last_key},
            )
            sub_list = data.get("submissionList")
            if not sub_list:
                if page_num == 1:
                    raise CloudflareOrAuthError(
                        "Empty submissionList returned. Check that your LeetCode cookies are valid."
                    )
                break

            submissions = sub_list.get("submissions") or []
            if not submissions:
                break

            new_in_page = 0
            accepted_in_page = 0
            for sub in submissions:
                sub_id = str(sub.get("id", ""))
                if not sub_id or sub_id in seen_ids:
                    continue
                seen_ids.add(sub_id)
                new_in_page += 1
                total_fetched += 1
                if sub.get("statusDisplay") == "Accepted":
                    accepted.append(sub)
                    accepted_in_page += 1

            if logger:
                logger.info(
                    "Page %d: fetched %d submissions (%d new, %d accepted) | total fetched=%d, total accepted=%d",
                    page_num,
                    len(submissions),
                    new_in_page,
                    accepted_in_page,
                    total_fetched,
                    len(accepted),
                )

            has_next = bool(sub_list.get("hasNext"))
            next_last_key = sub_list.get("lastKey")

            # Stop cleanly if server indicates no more pages or repeats identical page
            if not has_next or new_in_page == 0:
                break

            offset += len(submissions)
            if next_last_key:
                last_key = next_last_key

            if self.delay > 0:
                time.sleep(self.delay)

        return accepted, total_fetched

    def fetch_submission_details(self, submission_id: int) -> Dict[str, Any]:
        """Fetch full source code and question metadata for one accepted submission."""
        data = self._post_graphql(
            "submissionDetails",
            SUBMISSION_DETAILS_QUERY,
            {"submissionId": submission_id},
        )
        details = data.get("submissionDetails")
        if not details:
            raise RuntimeError(f"No submissionDetails returned for submission id {submission_id}")
        return details


def load_credentials() -> Tuple[str, str]:
    """
    Load LEETCODE_SESSION and LEETCODE_CSRF_TOKEN from environment variables,
    or prompt interactively without echoing secrets.
    """
    session_cookie = os.environ.get("LEETCODE_SESSION", "").strip()
    csrf_token = os.environ.get("LEETCODE_CSRF_TOKEN", "").strip()

    # Optional fallback if a user exported LEETCODE_COOKIE in "k=v; k2=v2" format
    raw_cookie = os.environ.get("LEETCODE_COOKIE", "").strip()
    if raw_cookie and (not session_cookie or not csrf_token):
        for part in raw_cookie.split(";"):
            if "=" in part:
                k, v = part.split("=", 1)
                k, v = k.strip(), v.strip()
                if k == "LEETCODE_SESSION" and not session_cookie:
                    session_cookie = v
                elif k == "csrftoken" and not csrf_token:
                    csrf_token = v

    if (not session_cookie or not csrf_token) and sys.stdin.isatty():
        if not session_cookie:
            session_cookie = getpass.getpass("Enter LEETCODE_SESSION (input hidden): ").strip()
        if not csrf_token:
            csrf_token = getpass.getpass("Enter LEETCODE_CSRF_TOKEN / csrftoken (input hidden): ").strip()

    if not session_cookie or not csrf_token:
        raise ValueError(
            "Missing credentials. Set LEETCODE_SESSION and LEETCODE_CSRF_TOKEN environment variables "
            "(never pass them on the command line or commit them to git)."
        )

    return session_cookie, csrf_token


def build_problem_folder(
    repo_dir: Path,
    existing_folders: Dict[str, List[Path]],
    question: Dict[str, Any],
    title_slug: str,
    id_field: str,
) -> Path:
    """Reuse an existing problem folder if present, otherwise build a new numbered folder path."""
    if existing_folders.get(title_slug):
        return existing_folders[title_slug][0]

    if id_field == "frontend":
        problem_num = str(question.get("questionFrontendId") or question.get("questionId") or "").strip()
    else:
        problem_num = str(question.get("questionId") or question.get("questionFrontendId") or "").strip()

    folder_name = f"{problem_num}-{title_slug}" if problem_num else title_slug
    return repo_dir / sanitize_filename_part(folder_name)


def run_backfill(
    client: LeetCodeGraphQLClient,
    repo_dir: Path,
    languages: Optional[Set[str]] = None,
    latest_only: bool = True,
    overwrite: bool = False,
    dry_run: bool = False,
    skip_md: bool = False,
    id_field: str = "frontend",
    page_size: int = 20,
    logger: Optional[logging.Logger] = None,
) -> Tuple[Dict[str, int], List[Path]]:
    """
    Execute the historical backfill operation and return (stats, created_or_updated_files).
    """
    log = logger or configure_logger()
    stats = {
        "fetched": 0,
        "accepted": 0,
        "candidates": 0,
        "processed": 0,
        "written": 0,
        "skipped": 0,
        "failed": 0,
    }
    touched_files: List[Path] = []

    log.info("Scanning existing repository folders in %s ...", repo_dir.resolve())
    slug_to_folders = scan_existing_repo(repo_dir)
    log.info("Found %d existing problem folders.", len(slug_to_folders))

    log.info("Fetching historical accepted submissions via LeetCode GraphQL API...")
    accepted, total_fetched = client.fetch_all_accepted_submissions(page_size=page_size, logger=log)
    stats["fetched"] = total_fetched
    stats["accepted"] = len(accepted)

    candidates = dedupe_submissions(accepted, latest_only=latest_only, allowed_languages=languages)
    stats["candidates"] = len(candidates)
    log.info(
        "Candidate submissions after filtering (latest_only=%s, languages=%s): %d",
        latest_only,
        ",".join(sorted(languages)) if languages else "all",
        len(candidates),
    )

    for idx, sub in enumerate(candidates, start=1):
        stats["processed"] += 1
        sub_id_raw = sub.get("id")
        slug = (sub.get("titleSlug") or "").strip()
        lang = (sub.get("lang") or "").strip().lower()
        ext = language_to_extension(lang)

        if not slug or sub_id_raw is None:
            stats["failed"] += 1
            log.warning("[%d/%d] [FAIL] Submission missing titleSlug or id.", idx, len(candidates))
            continue

        existing = slug_to_folders.get(slug, [])
        existing_code_files = find_existing_solutions(existing, ext)
        if existing_code_files and not overwrite:
            stats["skipped"] += 1
            log.info(
                "[%d/%d] [SKIP] %s (%s) already exists (%s)",
                idx,
                len(candidates),
                slug,
                lang,
                existing_code_files[0].relative_to(repo_dir),
            )
            continue

        try:
            sub_id = int(sub_id_raw)
            details = client.fetch_submission_details(sub_id)
            code = details.get("code")
            if code is None or not str(code).strip():
                raise RuntimeError(f"Empty source code for submission {sub_id}")

            question = details.get("question") or {}
            title = question.get("title") or sub.get("title") or slug
            title_slug = (question.get("titleSlug") or slug).strip()
            difficulty = question.get("difficulty") or "Unknown"
            content = question.get("content") or ""
            display_id = str(
                (question.get("questionFrontendId") if id_field == "frontend" else question.get("questionId"))
                or question.get("questionId")
                or question.get("questionFrontendId")
                or ""
            ).strip()

            ts = int(details.get("timestamp") or sub.get("timestamp") or 0)
            date_str = format_timestamp(ts) if ts > 0 else "unknown-date"
            runtime = sanitize_filename_part(format_metric(sub.get("runtime"), "N/A"))
            memory = sanitize_filename_part(format_metric(sub.get("memory"), "N/A"))

            folder_path = build_problem_folder(repo_dir, slug_to_folders, question, title_slug, id_field)
            code_filename = f"{date_str} - Accepted - runtime {runtime} - memory {memory}.{ext}"
            code_path = folder_path / code_filename
            md_path = folder_path / f"{folder_path.name}.md"

            if code_path.exists() and not overwrite:
                stats["skipped"] += 1
                log.info("[%d/%d] [SKIP] File already exists: %s", idx, len(candidates), code_path.relative_to(repo_dir))
            elif dry_run:
                stats["written"] += 1
                log.info(
                    "[%d/%d] [DRY-RUN] Would write %s",
                    idx,
                    len(candidates),
                    code_path.relative_to(repo_dir),
                )
            else:
                folder_path.mkdir(parents=True, exist_ok=True)
                slug_to_folders.setdefault(title_slug, [])
                if folder_path not in slug_to_folders[title_slug]:
                    slug_to_folders[title_slug].append(folder_path)

                if not skip_md and not md_path.exists():
                    md_content = STATEMENT_TEMPLATE.format(
                        question_id=display_id,
                        title=title,
                        difficulty=difficulty,
                        title_slug=title_slug,
                        content=content,
                    )
                    md_path.write_text(md_content, encoding="utf-8")
                    touched_files.append(md_path)

                if ext == "java":
                    code = ensure_java_util_import(str(code))
                code_path.write_text(code, encoding="utf-8")
                touched_files.append(code_path)
                stats["written"] += 1
                log.info("[%d/%d] [WRITE] %s", idx, len(candidates), code_path.relative_to(repo_dir))

            if client.delay > 0 and idx < len(candidates):
                time.sleep(client.delay)

        except CloudflareOrAuthError:
            # Stop immediately on Cloudflare / auth failures instead of hammering the endpoint.
            stats["failed"] += 1
            raise
        except Exception as exc:
            stats["failed"] += 1
            log.error("[%d/%d] [FAIL] %s (%s): %s", idx, len(candidates), slug, lang, exc)

    log.info(
        "Summary: fetched=%d accepted=%d candidates=%d processed=%d written=%d skipped=%d failed=%d",
        stats["fetched"],
        stats["accepted"],
        stats["candidates"],
        stats["processed"],
        stats["written"],
        stats["skipped"],
        stats["failed"],
    )
    return stats, touched_files


def git_commit_and_push(repo_dir: Path, files: List[Path], logger: logging.Logger) -> None:
    """Stage only the newly written files, commit, and push to origin."""
    if not files:
        logger.info("No new files to commit.")
        return

    rel_paths = [str(p.resolve().relative_to(repo_dir.resolve())) for p in files]
    subprocess.run(["git", "add", "--", *rel_paths], cwd=repo_dir, check=True)

    diff_check = subprocess.run(["git", "diff", "--cached", "--quiet"], cwd=repo_dir)
    if diff_check.returncode == 0:
        logger.info("No staged changes to commit.")
        return

    commit_msg = f"Backfill {len(files)} missing LeetCode solution files"
    subprocess.run(["git", "commit", "-m", commit_msg], cwd=repo_dir, check=True)
    subprocess.run(["git", "push"], cwd=repo_dir, check=True)
    logger.info("Committed and pushed %d files.", len(files))


def parse_args(argv: Optional[List[str]] = None) -> argparse.Namespace:
    parser = argparse.ArgumentParser(
        description="Backfill missing historical accepted LeetCode submissions via GraphQL API."
    )
    parser.add_argument(
        "--repo-dir",
        type=Path,
        default=Path("src"),
        help="Path to solutions directory (default: src)",
    )
    parser.add_argument(
        "--languages",
        type=str,
        default="",
        help="Comma-separated LeetCode language slugs to include (e.g. 'java' or 'java,mysql'). Default: all.",
    )
    parser.add_argument(
        "--all-submissions",
        action="store_true",
        help="Export all accepted submissions instead of only the latest accepted per problem/language.",
    )
    parser.add_argument(
        "--overwrite",
        action="store_true",
        help="Allow writing even if a solution for the same problem/language already exists.",
    )
    parser.add_argument(
        "--dry-run",
        action="store_true",
        help="Preview files that would be written without modifying the repository.",
    )
    parser.add_argument(
        "--skip-md",
        action="store_true",
        help="Do not generate problem statement .md files for newly added folders.",
    )
    parser.add_argument(
        "--id-field",
        choices=("internal", "frontend"),
        default="frontend",
        help="Number prefix for NEW folders: 'frontend' uses LeetCode's public problem number (default), "
        "'internal' uses LeetCode's internal questionId.",
    )
    parser.add_argument("--limit", type=int, default=20, help="GraphQL pagination page size (default: 20).")
    parser.add_argument(
        "--delay",
        type=float,
        default=1.5,
        help="Seconds to pause between API requests (default: 1.5).",
    )
    parser.add_argument(
        "--push",
        action="store_true",
        help="Commit and push ONLY the newly written solution files after backfill completes.",
    )
    return parser.parse_args(argv)


def main(argv: Optional[List[str]] = None) -> int:
    args = parse_args(argv)
    logger = configure_logger()

    allowed_languages: Optional[Set[str]] = None
    if args.languages.strip():
        allowed_languages = {lang.strip().lower() for lang in args.languages.split(",") if lang.strip()}

    try:
        session_cookie, csrf_token = load_credentials()
    except ValueError as exc:
        logger.error("%s", exc)
        return 1

    client = LeetCodeGraphQLClient(
        session_cookie=session_cookie,
        csrf_token=csrf_token,
        delay=args.delay,
    )

    try:
        stats, touched_files = run_backfill(
            client=client,
            repo_dir=args.repo_dir,
            languages=allowed_languages,
            latest_only=not args.all_submissions,
            overwrite=args.overwrite,
            dry_run=args.dry_run,
            skip_md=args.skip_md,
            id_field=args.id_field,
            page_size=max(1, min(args.limit, 50)),
            logger=logger,
        )
    except CloudflareOrAuthError as exc:
        logger.error("%s", exc)
        return 2
    except Exception as exc:
        logger.error("Backfill aborted: %s", exc)
        return 1

    if args.push and not args.dry_run and touched_files:
        try:
            git_commit_and_push(args.repo_dir, touched_files, logger)
        except subprocess.CalledProcessError as exc:
            logger.error("Git commit/push failed: %s", exc)
            return 1

    return 0 if stats["failed"] == 0 else 3


if __name__ == "__main__":
    sys.exit(main())
