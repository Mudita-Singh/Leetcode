import java.util.*;

class Solution {
    public int[] concatWithReverse(int[] nums) {

        int[] rev = new int[2*nums.length];
        int i;

        for( i =0 ; i < nums.length ; i++){
            rev[i] = nums[i];
        }
        
        int k = nums.length;

        for(int j = k-1 ; j >= 0 ; j--){
            rev[i] = nums[j];
            i++;
        }

        return rev;
    }
}