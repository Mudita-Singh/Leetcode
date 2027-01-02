import java.util.*;

class Solution {
    public int[] resultArray(int[] nums) {

       ArrayList<Integer> arr1 = new ArrayList<>();
       ArrayList<Integer> arr2 = new ArrayList<>();

       arr1.add(nums[0]);
       arr2.add(nums[1]);

       for(int i=2 ; i<nums.length ;i++){
        int num = nums[i];
        if(arr1.get(arr1.size()-1) > arr2.get(arr2.size()-1)){
            arr1.add(num);
        }else{
            arr2.add(num);
        }
       }

       int[] ans = new int[nums.length];
       int k=0;

       for(int num : arr1){
        ans[k] = num;
        k++;
       } 

       for(int num :arr2){
        ans[k] = num;
        k++;
       }

       return ans;
        
    }
}