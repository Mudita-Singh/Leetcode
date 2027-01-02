import java.util.*;

class Solution {
    public double champagneTower(int poured, int query_row, int query_glass) {

        double[][] dp = new double[query_row + 1][query_row + 1];

        dp[0][0] = poured;

        double overflow = 0;

        for(int i=0 ; i<query_row ;i++){
            for(int j=0 ; j <= i ; j++){
                overflow = Math.max(0 , dp[i][j] -1.0);

                if(overflow > 0){
                    dp[i+1][j] += overflow/2;
                    dp[i+1][j+1] += overflow/2;
                }

            }
        }

        return Math.min(1.0 , dp[query_row][query_glass]);       
    }
}