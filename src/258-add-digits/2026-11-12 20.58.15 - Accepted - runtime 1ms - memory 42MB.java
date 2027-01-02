import java.util.*;

class Solution {
    public int addDigits(int num) {

        while(num > 9){
            int val = num;
            int sum =0;

            while(val != 0){
                int digit = val%10;
                sum += digit;
                val = val/10;
                
            }
            num = sum;
        }
        return num;
    }
}