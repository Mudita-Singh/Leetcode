import java.util.*;

class Solution {
    public String shortestCompletingWord(String licensePlate, String[] words) {

        int[] required = new int[26];

       
        for (char c : licensePlate.toCharArray()) {
            if (Character.isLetter(c)) {
                c = Character.toLowerCase(c);
                required[c - 'a']++;
            }
        }

        String ans = "";

        for (String word : words) {

            int[] freq = new int[26];

           
            for (char c : word.toCharArray()) {
                freq[c - 'a']++;
            }

            boolean valid = true;

            
            for (int i = 0; i < 26; i++) {
                if (freq[i] < required[i]) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                if (ans.equals("") || word.length() < ans.length()) {
                    ans = word;
                }
            }
        }

        return ans;
    }
}
