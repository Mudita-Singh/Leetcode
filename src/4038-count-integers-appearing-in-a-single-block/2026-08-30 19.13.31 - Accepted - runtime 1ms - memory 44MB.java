import java.util.*;

class Solution {
    public int countSpecialIntegers(int[] nums) {

        boolean[] seen = new boolean[101];
        boolean[] special = new boolean[101];
        int count = 0;

        for(int num : nums){
            special[num] = true;
        }

        for(int i=0 ; i<nums.length ; i++){
            if(i == 0 || nums[i-1] != nums[i]){
                if(seen[nums[i]]){
                    special[nums[i]] = false;
                }

                seen[nums[i]] = true;
            }
        }

        for(int i=0 ; i<special.length ;i++){
            if(special[i]){
                count++;
            }
        }

        return count;
        
    }
}