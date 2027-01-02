import java.util.*;

class Solution {
    public boolean checkDivisibility(int n) {

        int sum =0;
        int digit =0;
        int product = 1;
        int num = n;

        while(n != 0){
            digit = n % 10;
            sum += digit;
            n = n/10;
        }

        n = num;

        while(num != 0){
            digit = num % 10;
            product *= digit;
            num = num/10;
        }

        sum += product;

        if(n%sum == 0) return true;
        else return false;
        
    }
}