import java.util.*;

class Solution {
    public int[] searchRange(int[] nums, int target) {

        int i = -1 , j = -1;
        int start = 0;
        int end = nums.length - 1;

        // first position
         while(start <= end){
            int mid = start + ( end - start)/2;
            if( target == nums[mid]){ 
                i = mid;
                end = mid -1;
                 
            } 
            else if ( target < nums[mid]){
                end = mid -1;
            }
            else{
                start = mid +1;
            }
         }
         
         // last position

         start = 0;
        end = nums.length - 1;
         while(start <= end){
            int mid = start + ( end - start)/2;
            if( target == nums[mid]){ 
                j = mid;
                start = mid+1;
                 
            } 
            else if ( target < nums[mid]){
                end = mid -1;
            }
            else{
                start = mid +1;
            }
         }
        return new int[] {i , j};
    }
}