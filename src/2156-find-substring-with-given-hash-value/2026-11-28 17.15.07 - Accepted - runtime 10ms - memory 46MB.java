import java.util.*;

class Solution {
    public String subStrHash(String s, int power, int modulo, int k, int hashValue) {

        long hash = 0;
        long deg = 1;

        for(int i = s.length()-k; i < s.length(); i++) {
            int ch = s.charAt(i)-'a'+1;
            hash = (hash + ch * deg) % modulo;
            deg = (deg * power) % modulo;
        }

        deg = 1;
        for(int i = 0; i < k-1; i++) {
            deg = (deg * power) % modulo;
        }

        int ans = -1;

        if(hash == hashValue) {
            ans = s.length()-k;
        }

        for(int i = s.length()-k-1; i >= 0; i--) {
            int incoming = s.charAt(i)-'a'+1;
            int outgoing = s.charAt(i+k)-'a'+1;

            hash = (hash - outgoing*deg % modulo + modulo) % modulo;
            hash = (hash*power + incoming) % modulo;

            if(hash == hashValue) {
                ans = i;
            }
        }

        return ans == -1 ? "" : s.substring(ans, ans+k);
    }
}