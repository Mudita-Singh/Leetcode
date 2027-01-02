import java.util.*;

class Solution {
    public boolean isPowerOfTwo(int n) {

      return checkPower( n  , 0);
        
    }
    public static boolean checkPower( int n , int power ){

        if( Math.pow(2 , power) == n ){
            return true;
        }
        if( Math.pow(2 , power) > n){
            return false;
        }

        return checkPower(n , power+1);
    }
}