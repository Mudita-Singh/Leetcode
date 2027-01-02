import java.util.*;

class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {

        HashMap<Integer , Integer> hm = new HashMap<>();

        int count = 0 , i = 0 , sum = 0;
        hm.put(0,1);

        while(i < nums.length){
            sum += nums[i];

            if(hm.containsKey(sum- goal)){
                count += hm.get(sum-goal);
            }

            hm.put(sum , hm.getOrDefault(sum , 0)+1);
            i++;

        }

        return count;
        
    }
}