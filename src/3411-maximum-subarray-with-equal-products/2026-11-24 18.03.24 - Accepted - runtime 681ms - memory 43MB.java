import java.util.*;

class Solution {
    public int maxLength(int[] nums) {

        int max=0;

        for(int i=0 ; i<nums.length ;i++){
            for(int j=i ; j<nums.length ; j++){

                int prod = product(i , j , nums);
                int gcdresult =nums[i];
                for(int k=i ; k<=j ; k++){
                    gcdresult = gcd(gcdresult , nums[k]);
                }
                int lcmresult =1;
                for(int k=i ; k<=j ; k++){
                    lcmresult = lcm(lcmresult ,nums[k]); 
                    
                }
                if(prod == gcdresult * lcmresult){
                    int len = j-i+1;
                    max = Math.max(max , len);
                }
                
            }
        }

        return max;
        
    }

    int product(int i , int j , int[] nums){
        int prod = 1;
        for(int k = i ; k<= j ;k++){
            prod *= nums[k];
        }

        return prod;
    }

    int gcd(int a , int b){

        while(b != 0){
            int temp = b;
            b = a%b;
            a = temp;
        }

        return a;      
    }

    int lcm(int a , int b){
        int max = Math.max(a , b);

        while(true){
            if(max % a == 0 && max % b == 0){
                return max;
            }
            max++;
        }
    }
}