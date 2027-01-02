import java.util.*;

class Solution {
    public int findPermutationDifference(String s, String t) {
        
        int[] ch = new int[26];
        int sum =0;

        for(int i=0 ; i < t.length() ;i++){
            char c = t.charAt(i);
            ch[c-'a'] = i;
        }

        for(int i=0 ;i<s.length() ;i++){
            char c = s.charAt(i);

            sum += Math.abs(i -ch[c-'a']);
        }

        return sum;
    }
}