import java.util.*;

class Solution {
    public int countDominantElements(int[] nums) {

        int count=0;
        if(nums.length == 1)return 1;

        for(int i=0 ; i<nums.length ; i++){
            double avg = 0;
            if(i == 0){
                avg = nums[i+1];
            }else if(i == nums.length-1){
                avg = nums[i-1];
            }else{
                avg = (nums[i-1] + nums[i+1])/2.0;
            }

            if((double)nums[i] >= avg)count++;
        }

        return count;
        
    }
}