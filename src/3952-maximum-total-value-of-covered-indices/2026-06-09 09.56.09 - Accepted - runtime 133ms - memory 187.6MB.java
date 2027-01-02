import java.util.*;

class Solution {
    long[][] dp;

    public long maxTotal(int[] nums, String s) {
        int n = nums.length;
        dp = new long[n][2];

        for (int i = 0; i < n; i++) {
            dp[i][0] = -1;
            dp[i][1] = -1;
        }

        return helper(nums, s, n - 1, 0);
    }

    long helper(int[] nums, String s, int i, int carry) {
        if (i < 0) {
            return 0;
        }

        if (dp[i][carry] != -1) {
            return dp[i][carry];
        }

        long ans;

        if (s.charAt(i) == '0') {
            if (carry == 1) {
                // index i is covered by a token from i+1
                ans = nums[i] + helper(nums, s, i - 1, 0);
            } else {
                // index i is uncovered
                ans = helper(nums, s, i - 1, 0);
            }
        } else { // s[i] == '1'

            if (carry == 0) {
                // Option 1: keep token at i
                long stay = nums[i] + helper(nums, s, i - 1, 0);

                // Option 2: move token to i-1
                long move = helper(nums, s, i - 1, 1);

                ans = Math.max(stay, move);
            } else {
                // index i already covered by token from i+1

                // Token at i stays (wasted), no carry to left
                long stay = nums[i] + helper(nums, s, i - 1, 0);

                // Token at i moves to i-1
                long move = nums[i] + helper(nums, s, i - 1, 1);

                ans = Math.max(stay, move);
            }
        }

        return dp[i][carry] = ans;
    }
}