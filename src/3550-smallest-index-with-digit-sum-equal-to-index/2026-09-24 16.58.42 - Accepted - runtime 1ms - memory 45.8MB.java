import java.util.*;

class Solution {
    public int smallestIndex(int[] nums) {


        for(int i=0 ; i<nums.length ;i++){
            int num = nums[i];

            if(nums[i] < 10 && nums[i] == i)return i;
            else{
                int sum = 0;
                while(num != 0){
                    int digit = num%10;
                    sum += digit;
                    num = num/10;

                }

                if(sum == i)return i;
            }
        }

        return -1;
        
    }
}