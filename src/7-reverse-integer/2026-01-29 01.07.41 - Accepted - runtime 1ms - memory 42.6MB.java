import java.util.*;

class Solution {
    public int reverse(int x) {

        int num = 0;
        int digit = 0;
        int numNew = 0;

        while( x != 0){
            digit = x % 10;
            numNew = num*10 + digit;
            
            if( (numNew - digit)/10 != num){
                return 0;
            }

            num = numNew;
            x = x/10;
        }

        return num;
    }
}