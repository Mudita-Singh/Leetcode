import java.util.*;

class Solution {
    public int maxFreqSum(String s) {

        int[] freq = new int[26];  

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int vowelMax = 0;
        int consonantMax = 0;

       
        for (int i = 0; i < 26; i++) {
            int count = freq[i];
            if (count == 0) continue; 

            char ch = (char) ('a' + i);
            if (isVowel(ch)) {
                if (count > vowelMax) {
                    vowelMax = count;  
                }
            } else {
                if (count > consonantMax) {
                    consonantMax = count;  
                }
            }
        }

        return vowelMax + consonantMax;
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}




    
        
   