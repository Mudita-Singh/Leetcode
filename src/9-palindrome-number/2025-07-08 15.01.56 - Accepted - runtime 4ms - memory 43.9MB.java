import java.util.*;

class Solution {
    public boolean isPalindrome(int x) {
        if( x < 0) return false;

        int num = 0;
        int a = 0;
        int b = x;

        while(x!=0){
            a = x%10;
            num = num*10 + a;
            x = x/10 ;
        }
        
        return num == b;
    }
}