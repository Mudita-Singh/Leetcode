import java.util.*;

// in place approach

class Solution {
    public int[] buildArray(int[] nums) {
        // nums[i] = old value + n * new value
        // new value = nums[nums[i]] % n

        int n = nums.length;

        for( int i =0 ; i < n ; i++){
             nums[i] = nums[i]+ n* ( nums[nums[i]] % n);
        }

        for( int i = 0 ; i < n ; i++){
            nums[i] = nums[i] / n ;
        }

        return nums;
    }
}
