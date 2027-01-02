import java.util.*;

class Solution {
    public List<String> findRepeatedDnaSequences(String s) {

        int k = 10;
        long base = 31L;
        long mod = 1_000_000_007L;
        long hash = 0L;
        int n = s.length();
        long power = 1L;

        List<String> list = new ArrayList<>();

        if(n < k) return list;

        HashMap<Long, HashSet<String>> map = new HashMap<>();
        HashSet<String> result = new HashSet<>();

        for(int i = 0; i < k; i++) {
            int ch = s.charAt(i) - 'A' + 1;
            hash = (hash * base + ch) % mod;

            if(i < k-1) {
                power = (power * base) % mod;
            }
        }

        String first = s.substring(0, k);

        map.put(hash, new HashSet<>());
        map.get(hash).add(first);

        for(int i = k; i < n; i++) {

            int incoming = s.charAt(i) - 'A' + 1;
            int outgoing = s.charAt(i-k) - 'A' + 1;

            hash = (hash - outgoing * power % mod + mod) % mod;
            hash = (hash * base + incoming) % mod;

            int start = i-k+1;

            String curr = s.substring(start, start+k);

            map.putIfAbsent(hash, new HashSet<>());

            if(map.get(hash).contains(curr)) {
                result.add(curr);
            } else {
                map.get(hash).add(curr);
            }
        }

        return new ArrayList<>(result);
    }
}