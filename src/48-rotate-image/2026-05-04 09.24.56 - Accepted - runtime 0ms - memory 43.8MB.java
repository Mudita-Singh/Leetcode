import java.util.*;

class Solution {
    public void rotate(int[][] matrix) {

        for(int i = 0 ; i < matrix.length ; i++){
            for(int j = i ; j < matrix[i].length ; j++){
                int temp = matrix[j][i];
                matrix[j][i] = matrix[i][j];
                matrix[i][j] = temp;
            }
        }

        int right  , left ;

        for(int i = 0 ; i < matrix.length ; i++){

            left = 0;
            right = matrix[i].length - 1;

            while(left < right){
                int temp = matrix[i][left] ;
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp ;

                left ++;
                right--;
            }
        
        }
        
    }
}