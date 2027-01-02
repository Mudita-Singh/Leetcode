import java.util.*;

class Solution {
    public int characterReplacement(String s, int k) {

        HashMap<Character , Integer> map = new HashMap<>();
        int left =0 , maxFreq=0 , ans=0;

        for(int i=0 ; i<s.length() ;i++){
            char ch = s.charAt(i);
            map.put(ch , map.getOrDefault(ch ,0)+1);
            
            maxFreq = Math.max(map.get(ch) , maxFreq);

            while( (i - left +1) - maxFreq > k){
                map.put(s.charAt(left) , map.get(s.charAt(left))-1);
                left++;
            }

            ans = Math.max(ans , i-left+1);
        }

        return ans;

       
       
    }
}