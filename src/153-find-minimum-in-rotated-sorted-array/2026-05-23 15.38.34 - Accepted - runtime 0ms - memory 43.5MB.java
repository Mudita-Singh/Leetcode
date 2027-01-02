import java.util.*;

class Solution {
    public int findMin(int[] nums) {

        int start = 0;
        int end = nums.length-1;
        

        while(start < end){
            int mid = start +(end - start)/2;

            if(mid == start && mid == end)return mid;
    
            if(nums[mid] > nums[end]){
                start = mid+1;
            }else{
                end= mid;  //mid can be minimum
            }
        }
        

        return nums[start];
    }
}