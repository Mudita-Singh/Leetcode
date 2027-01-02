import java.util.*;

class Solution {
    public int minimumSwaps(int[] nums) {

        int count =0;
        int total = 0;

        for(int i =0 ; i < nums.length ; i++){
            if(nums[i] == 0){
                total++;
            }
        }
        int i =nums.length-1;

        while(total != 0){
            if(nums[i] != 0){
                count++;
            }
            i--;
            total--;
        }


        return count;
        
    }
}