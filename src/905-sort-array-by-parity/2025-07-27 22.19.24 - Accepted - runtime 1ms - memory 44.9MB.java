import java.util.*;

class Solution {
    public int[] sortArrayByParity(int[] nums) {

    return sort(nums, 0,nums.length-1) ;
        
    }

    int[] sort(int[] nums,int s,int e){
        while(s<e){

            if(nums[s]%2!=0 && nums[e]%2==0){
                
                int temp = nums[s];
                nums[s] = nums[e];
                nums[e] = temp;
                s++;
                e--;
            }
            else if(nums[s]%2!=0 && nums[e]%2!=0){
                e--;
            }
            else if(nums[s]%2==0 && nums[e]%2==0){
                s++;
            }
            else{

            s++;
            e--;
            }

        }
        return nums;
    }
        
    }

