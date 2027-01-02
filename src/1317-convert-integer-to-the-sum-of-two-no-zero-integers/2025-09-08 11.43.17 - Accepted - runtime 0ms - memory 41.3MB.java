import java.util.*;

class Solution {
    public int[] getNoZeroIntegers(int n) {

        for( int i = 1 ; i < n ; i ++){
            int j = n - i;

            if(no_Zero(i) && no_Zero(j)){
                return new int[] {i , j};
            }

            
        }
        return new int[] {-1 , -1};
    }

    public boolean no_Zero( int num ){

        while( num > 0 ){
            int a  = num % 10 ;
            if ( a == 0){
                return false;
            } 
            num = num / 10 ;
        }

        return true ;
    }
}
