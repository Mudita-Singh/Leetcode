import java.util.*;

class Solution {
    public boolean isPowerOfFour(int n) {
        
        return checkPower( n  , 0);
        
    }
    public static boolean checkPower( int n , int power ){

        if( Math.pow(4 , power) == n ){
            return true;
        }
        if( Math.pow(4 , power) > n){
            return false;
        }

        return checkPower(n , power+1);
    
    }
}