import java.util.*;

class Solution {
    public int trap(int[] height) {
        // int area =0 , sum=0;

        // int[] left = new int[height.length];
        // int[] right = new int[height.length];
        // int max=0;

        // for(int i=0 ; i<height.length ;i++){
        //     max = Math.max(max,height[i]);
        //     left[i] = max;
        // } 
        // max =0;

        // for(int i= height.length-1 ;i >= 0 ;i--){
        //     max = Math.max(max , height[i]);
        //     right[i] = max;
        // }

        // for(int i=1 ; i<height.length-1 ;i++){
        //     area = Math.min(right[i] , left[i]) - height[i];
        //     sum += area;
        // }


        // return sum;

        int left =0;
        int right = height.length-1;
        int leftmax =0 , rightmax =0 , area =0;

        for(int i=0 ;i<height.length ;i++){
            if(height[left] < height[right]){
                if(height[left] >= leftmax){
                    leftmax = height[left];
                }else{
                    area += leftmax - height[left];
                }

                left++; 
            }else{
                if(height[right] >= rightmax){
                    rightmax = height[right];
                }else{
                    area += rightmax - height[right];
                }

                right--;

            }
        }

        return area;
    }
}