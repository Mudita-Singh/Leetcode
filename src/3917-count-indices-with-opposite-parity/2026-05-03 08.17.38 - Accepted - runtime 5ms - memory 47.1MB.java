import java.util.*;

class Solution {
    public int[] countOppositeParity(int[] nums) {

        int i  = 0;
        int j = 0;
        int ans = 0;
        int[] result = new int[nums.length];

         //if(nums.length == 1) return result;

        for(i = 0 ; i < nums.length; i++){
            j = i + 1;
            while( j < nums.length ){
                if(nums[i] % 2 == 0 && nums[j] % 2 != 0){
                    ans++;
                    
                }
                if (nums[j] % 2 == 0 && nums[i] % 2 != 0){
                    ans++;
                }
                j++;
                
            }

            result[i] = ans;
            ans = 0;
        }

        return result;
        
    }
}