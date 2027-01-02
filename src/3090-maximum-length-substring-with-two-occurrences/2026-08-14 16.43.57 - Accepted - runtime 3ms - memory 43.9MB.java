import java.util.*;

class Solution {
    public int maximumLengthSubstring(String s) {

        int left =0 , max=0;

        HashMap<Character , Integer> map = new HashMap<>();

        for(int right=0 ; right<s.length() ;right++){
            char ch = s.charAt(right);

            while(map.containsKey(ch) && map.get(ch) == 2){
                char c = s.charAt(left);
                map.put(c , map.get(c)-1);
                left++;
            }

            map.put(ch , map.getOrDefault(ch , 0)+1);
            max = Math.max(max , right - left + 1);
        }

        return max;
        
    }
}