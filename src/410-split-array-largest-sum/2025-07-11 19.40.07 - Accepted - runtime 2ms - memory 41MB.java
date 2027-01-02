import java.util.*;

class Solution {
    public int splitArray(int[] nums, int k) {

        int start = 0;
        int end = 0;

        // find start and end range 
        for( int i = 0 ; i < nums.length ; i++){
            start = Math.max( start , nums[i]);
            end = end + nums[i];
        }

        // applying binary search to search in the range of start and end 

        while( start < end){

            int mid = start + ( end - start)/2;

            int sum = 0;
            int pieces = 1;

            for(int num : nums){
                if( sum + num > mid){
                    sum = num ;
                    pieces ++ ;
                }
                else{
                    sum = sum + num;
                } 
            }

            // check if pieces divided are less than equals to k or greater than k

             if(pieces <= k){
                    end = mid;
                }
                else{
                    start = mid + 1; 
                }
        }

        return end ; // start == end == mid 
    }
}