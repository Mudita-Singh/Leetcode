import java.util.*;

class Solution {
    public String mapWordWeights(String[] words, int[] weights) {

        StringBuilder sb = new StringBuilder();
      
        for(int i=0 ; i<words.length ;i++){
            int n = words[i].length();
            int j=0;
            int sum=0;

            while(j<n){
                char ch = words[i].charAt(j);
                sum += weights[ch - 'a'];
                j++;
            }
            sum = sum % 26;
            char ans =(char)('z' -sum);
            sb.append(ans);
        }

        return sb.toString();
        
    }
}