import java.util.*;

class Solution {
    public int minimumCost(int[] nums) {

        int num = nums[0];
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;

        for(int i = 1 ; i < nums.length ; i++){

            if(nums[i] < min1){
                min2 = min1;
                min1 = nums[i];
                continue;
            }
            if(nums[i] < min2){
                min2 = nums[i];
            }
            
        }
        
        return num + min1 + min2;
        
    }
}