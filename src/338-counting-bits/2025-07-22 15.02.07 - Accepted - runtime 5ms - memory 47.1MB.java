import java.util.*;

class Solution {
    public int[] countBits(int n) {
        
        int[] ans = new int[n+1];
        int count;
        int num;

        for ( int i = 0 ; i <= n ; i++){

            count = 0;
            num = i;

            while( num != 0 ){
                if((num & 1) == 1){ count ++ ;}
                num = num >> 1;
            }

            ans[i] = count ;
        }

            return ans ;
            
        }
}