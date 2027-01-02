import java.util.*;

class Solution {
    public int[] shortestToChar(String s, char c) {

        /*ArrayList<Integer> list = new ArrayList<>();

        for(int i=0 ; i<s.length() ;i++){
            if(s.charAt(i) == c){
                list.add(i);
            }
        }

        int[] ans = new int[s.length()];

        for(int i=0 ; i<s.length() ; i++){
            int min = Integer.MAX_VALUE;
            for(int num : list){
                int diff = Math.abs(num - i);
                if(diff < min)
                {ans[i] = diff;
                min = diff;}
            }
        }

        return ans;*/
        

        int n = s.length();
        int[] ans = new int[n];

        int prev = -n;

        
        for(int i = 0; i < n; i++){
            if(s.charAt(i) == c){
                prev = i;
            }

            ans[i] = i - prev;
        }

        prev = 2 * n;

        for(int i = n - 1; i >= 0; i--){
            if(s.charAt(i) == c){
                prev = i;
            }

            ans[i] = Math.min(ans[i], prev - i);
        }

        return ans;
    

        
    }
}