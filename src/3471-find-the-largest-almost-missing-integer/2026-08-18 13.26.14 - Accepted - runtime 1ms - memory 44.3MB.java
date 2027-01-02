import java.util.*;

class Solution {
    public int largestInteger(int[] nums, int k) {

        int[] count = new int[51];
        int n = nums.length;

        if(k == n){
            int max = -1;
            for(int num : nums){
                max = Math.max(max , num);
            }

            return max;
        }

        for(int num : nums){
            count[num]++;
        }

        if(k == 1){
            int max = -1;
            for(int num : nums){
                if(count[num] == 1){
                    max = Math.max(max ,num);
                }
            }

            return max;
        }

        int max = -1;

        if(count[nums[0]] == 1){
            max = Math.max(max , nums[0]);
        }

        if(count[nums[n-1]] == 1){
            max = Math.max(max , nums[n-1]);
        }

        return max;
        
    }
}