import java.util.*;

class Solution {
    public int longestCommonPrefix(int[] arr1, int[] arr2) {

        int ans = 0;

        HashSet<String> set = new HashSet<>();

        for(int i = 0 ; i < arr1.length ; i++){

            String num1 = String.valueOf(arr1[i]);

            for(int j =1 ; j <= num1.length() ; j++){
                set.add(num1.substring(0 , j));
            }
        }

        for(int i =0 ; i < arr2.length ; i++){
            String num2 = String.valueOf(arr2[i]);

            for(int j =1 ; j <= num2.length() ; j++){
                if(set.contains(num2.substring(0 , j))){

                    ans = Math.max(ans , num2.substring(0 , j).length());

                }
            }
        }
        
        return ans;
    }
}