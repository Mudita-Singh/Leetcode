import java.util.*;

class Solution {
    public int maximalSquare(char[][] matrix) {

        //the cells in the first row /col can make a 1x1 sq so if it is 1 then a sq of len 1 , if 0 then a sq. of len 0 , but for other cells we view it as the bottom right of a sq , so if that cell is 0 then we just put 0 cz it can't take part in making a sq. and if it is 1 then we will consider it cz it can at least make a sq. of len 1 and we will see other 3 top left diagonal cells to get the min cz if any of them contains a 0 then again we can't make a bigger sq. , so we just do 1 + min of all 3

        int n = matrix.length;
        int m = matrix[0].length;
        int max = 0;

        int[][] dp = new int[n][m];

        for(int i= 0 ; i<n ; i++){
            dp[i][0] = matrix[i][0] - '0';
            max = Math.max(max , dp[i][0]);
        }

        for(int j =0; j<m ;j++){
            dp[0][j] = matrix[0][j] - '0';
            max = Math.max(max , dp[0][j]);
        }

        for(int i=1 ; i<n ; i++){
            for(int j=1 ; j<m ; j++){
                if(matrix[i][j] -'0' == 1){
                    dp[i][j] = 1+ Math.min(dp[i][j-1]  , Math.min(dp[i-1][j-1] , dp[i-1][j]));
                }

                max = Math.max(max , dp[i][j]);
            }
        }

        return max*max;        
    }
}