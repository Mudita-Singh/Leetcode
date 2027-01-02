import java.util.*;

class Solution {
    public int maxProduct(int[] nums) {

        int min = nums[0];
        int max = nums[0];
        int ans = nums[0];

        int tempMin =0 , tempMax=0;

        for(int i=1 ; i<nums.length ;i++){
            
            tempMax = Math.max(nums[i] , Math.max(nums[i]*max , nums[i]*min));
            tempMin = Math.min(nums[i] , Math.min(nums[i]*max , nums[i]*min));

            min = tempMin;
            max = tempMax;

            ans = Math.max(ans , max);
        }

        return ans;
        
    }
}