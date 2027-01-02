import java.util.*;

class Solution {
    public int minimumDeletions(int[] nums) {

        int frontmin=0 , backmin =0  , frontmax =0 , backmax =0;
        int minimum=Integer.MAX_VALUE , maximum = Integer.MIN_VALUE;
        int min =0 , max =0;
        int n = nums.length;

        for(int i=0 ;i<nums.length ; i++){

            if(nums[i] > maximum){
                maximum = nums[i];
                max = i;
            }

            if(nums[i] < minimum){
                minimum = nums[i];
                min = i;
            }
        }

        frontmin = min + 1;
        backmin = n - min;
        frontmax = max+1;
        backmax = n - max;

        /*if(frontmin <= backmin && frontmax <= backmax){
            return Math.max(frontmin , frontmax);
        }else if(frontmin > backmin && frontmax > backmax){
            return Math.max(backmin , backmax);
        }else if(frontmin < backmin && frontmax > backmax){
            return frontmin + backmax;
        }else{
            return backmin + frontmax;
        }*/

        return Math.min(Math.min(Math.min(Math.max(frontmin , frontmax) ,Math.max(backmin , backmax)) , frontmin + backmax) , backmin + frontmax );
        
    }
}