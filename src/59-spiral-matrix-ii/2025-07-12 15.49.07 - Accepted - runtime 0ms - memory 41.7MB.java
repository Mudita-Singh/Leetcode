import java.util.*;

class Solution {
    public int[][] generateMatrix(int n) {

        int[][] arr = new int[n][n];
        int left = 0;
        int right = arr[0].length -1 ;
        int top = 0;
        int bottom = arr.length -1;
        int count = 1;

        while(left <= right && top <= bottom){
            for( int i = left ; i<=right ; i++){
                arr[top][i] = count;
                count++;
            }
            top++;

            for( int i = top ; i<=bottom ; i++){
                arr[i][right] = count;
                count++;
            }
            right--;

            if( top <= bottom)
            {for( int i = right ; i>=left ; i--){
                arr[bottom][i] = count;
                count++;
            }
            bottom--;}

            if( left <= right)
           { for( int i = bottom ; i>= top ; i--){
                arr[i][left] = count;
                count++;
            }
            left++;
            }
        }

         return arr;

    }
}