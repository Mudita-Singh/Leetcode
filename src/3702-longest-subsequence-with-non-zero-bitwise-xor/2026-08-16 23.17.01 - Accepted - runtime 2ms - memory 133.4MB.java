import java.util.*;

class Solution {
    public int longestSubsequence(int[] nums) {

        int xor =0 ;
        boolean notZero = false;

        for(int num : nums){
            xor ^= num;

            if(num != 0){
                notZero = true;
            }
        }

        if(xor != 0){
            return nums.length;

        }

        if(notZero){
            return nums.length -1;
        }

        return 0;
        
    }
}