import java.util.*;

class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        //Arrays.sort(nums);

        List<Integer> list = new ArrayList<>();
        int less=0, equal=0;

        for(int i=0 ; i< nums.length ; i++){
            if(nums[i] == target){
                equal++;
            }else if(nums[i] < target){
                less++;
            }
        }

        int i=less;

        while(i < less+equal){
            list.add(i);
            i++;
        }

        return list;
    }
}