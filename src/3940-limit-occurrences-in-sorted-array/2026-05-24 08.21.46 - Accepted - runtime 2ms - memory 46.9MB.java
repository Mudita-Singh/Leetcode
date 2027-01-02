import java.util.*;

class Solution {
    public int[] limitOccurrences(int[] nums, int k) {

        ArrayList<Integer> arr = new ArrayList<>();
        int count =1;

        for(int i =1; i < nums.length ; i++){
            if(nums[i-1] ==nums[i]){
                count++;
            }else{
                for(int j =0 ; j < Math.min(count , k) ; j++){
                    arr.add(nums[i-1]);
                }
                count =1;
            }
        }

        for(int j =0 ; j <Math.min(count , k) ; j++){
            arr.add(nums[nums.length-1]);
        }

        int[] ans = new int[arr.size()];
        int i =0;

        for(Integer a : arr){
            ans[i] = a;
            i++;
        }

        return ans;
        
    }
}