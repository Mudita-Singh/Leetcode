import java.util.*;

class Solution {
    public String digitSum(String s, int k) {

        StringBuilder sb = new StringBuilder(s);

        while(sb.length() > k){
            StringBuilder result = new StringBuilder();

            int i=0;
            while(i<sb.length()){
                int min = Math.min(i+k , sb.length());
                int sum=0;
                for(int j=i ; j<min ;j++){
                    sum += sb.charAt(j)-'0';
                }
                i = i+k;

                result.append(sum);
            }
            sb = result;
        }

        return sb.toString();

        
        
    }
}