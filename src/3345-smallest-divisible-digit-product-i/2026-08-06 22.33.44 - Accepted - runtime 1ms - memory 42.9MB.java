import java.util.*;

class Solution {
    public int smallestNumber(int n, int t) {

        int product = 1 , digit = 0 , num = n;

        while(n != 0){
             digit = n%10;
             product *= digit;
             n = n/10;
        }

        if(n == 0 && product % t ==0)return num;

        return smallestNumber(num +1 , t);
        
    }
}