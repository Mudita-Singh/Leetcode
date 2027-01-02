import java.util.*;

class Solution {
    public int numOfSubarrays(int[] arr) {

       /* int num = 0;

        for(int i=0 ; i<arr.length ; i++){
            int sum =0;
            for(int j = i ; j<arr.length ;j++){
                sum += arr[j];

                if(sum % 2 != 0)num ++;
            }
        }

        return (int)num %(int)(Math.pow(10 , 9)+7);*/


        int MOD = (int)Math.pow(10 , 9)+7;

        // even+ odd = odd
        // odd + even = odd

        int sum=0 ,even=1 , odd=0;
        long ans=0;
       System.out.println(sum);
        for(int num : arr){
            sum = (sum + num)%2;

            if(sum == 1){
                //odd
                ans = (ans + even) %MOD;
                odd++; 
            }else{
                //even
                ans = (ans + odd)%MOD;
                even++;
            }
        }

        return (int)ans;
        
    }
}