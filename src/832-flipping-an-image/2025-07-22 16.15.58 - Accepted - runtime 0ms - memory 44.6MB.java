import java.util.*;

class Solution {
    public int[][] flipAndInvertImage(int[][] image) {

        for ( int i = 0 ; i < image.length ; i++){

            int nums = image[i].length - 1 ;
            int j = 0;

            while( j <= nums ){

                int temp = image[i][j] ^ 1 ;       // flipping and inverting 
                image[i][j] = image[i][nums] ^ 1;
                image[i][nums] = temp ; 

                nums-- ;
                j++ ;

            }


        }

       return image ; 
    }
}