import java.util.*;

class Solution {
    public int subsetXORSum(int[] nums) {

        int xor =0;

        return sol(0 ,xor , nums);
        
    }

    int sol(int idx , int xor , int[] nums){
        if(idx == nums.length)return xor;

        int a = sol(idx+1 , xor , nums);
        int b = sol(idx+1 , xor^nums[idx] , nums);

        return a+b;
    }
}