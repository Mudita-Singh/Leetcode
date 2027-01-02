import java.util.*;

class Solution {
    public String mergeAlternately(String word1, String word2) {

    
        StringBuilder sb = new StringBuilder();

        int k = 0 , j = 0;

        while( j < word1.length() || j < word2.length()){

            if(j < word1.length()){
                sb.append(word1.charAt(j));
            }

            if(j < word2.length()){
                sb.append(word2.charAt(j));
            }

            j++;
        }

        return sb.toString();
        
    }
}