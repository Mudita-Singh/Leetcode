import java.util.*;

class Solution {
    public int sumOfPrimesInRange(int n) {

        int reverse = 0;
        int temp = n;

        while(temp != 0){
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp = temp / 10;
        }

        int min = Math.min(reverse , n);
        int max = Math.max(reverse , n);
        int sum = 0;
        boolean prime = false;

        for(int i = min ; i <= max ; i++){
            if(i <= 1)continue; 
            prime = true;  
            for(int j = 2 ; j <= Math.sqrt(i) ; j++){
                if(i % j == 0){
                    prime = false;
                    break;
                    
                }
            }

            if(prime){
                sum += i;
            }
        }


        return sum;
        
        
    }
}