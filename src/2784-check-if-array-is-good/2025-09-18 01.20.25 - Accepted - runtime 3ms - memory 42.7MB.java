import java.util.*;

class Solution {
    public boolean isGood(int[] nums) {

        if(nums.length < 2 ) return false; 


        Arrays.sort( nums );

        int i ;

        for( i = 0 ; i < nums.length - 2 ; i++){
            if( nums[i] !=  i+1){
                return false;
            }

        }

        if(nums[nums.length - 2] == nums[nums.length-1] && nums[nums.length-1]== i + 1){
            return true;
        }

        return false;
        
    }
}