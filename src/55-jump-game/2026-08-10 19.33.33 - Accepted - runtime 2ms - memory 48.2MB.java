import java.util.*;

class Solution {
    public boolean canJump(int[] nums) {

        int max = 0 , i=0;

        while(i < nums.length){
          if(i > max)return false;
          else {
            max = Math.max(max , i+nums[i]);
            if(max >= nums.length)return true;
          }
          i++;
        }

        return true;
        
    }
}