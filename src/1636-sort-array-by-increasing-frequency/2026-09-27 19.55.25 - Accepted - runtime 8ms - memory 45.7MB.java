import java.util.*;

class Solution {
    public int[] frequencySort(int[] nums) {

        HashMap<Integer , Integer> map = new HashMap<>();

        for(int i=0 ; i<nums.length ;i++){
            map.put(nums[i] , map.getOrDefault(nums[i] , 0)+1);
        }

        Integer[] ans = new Integer[nums.length];


        for(int i=0 ; i<nums.length ;i++){
            ans[i] = nums[i];
        }

        Arrays.sort(ans , (a,b)->{
            if(map.get(a) == map.get(b)){
                return b-a;
            }

            return map.get(a)-map.get(b);


        });

        int[] result = new int[nums.length];

        for(int i=0 ; i<nums.length ; i++){
            result[i] = ans[i];
        }

        return result;
        
    }
}