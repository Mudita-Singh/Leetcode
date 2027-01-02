import java.util.*;

class Solution {
    public List<Integer> majorityElement(int[] nums) {

        int n = nums.length ;
        int max = n/3;

        List<Integer> result = new ArrayList<>();

        HashMap<Integer , Integer > map = new HashMap<>();

        for(int i = 0 ; i < nums.length ; i++){

            map.put(nums[i] , map.getOrDefault( nums[i] , 0) + 1);

        }

        for(Map.Entry<Integer , Integer> set : map.entrySet()){
            if(set.getValue() > max){
                result.add(set.getKey());
            }
        }

      return result;
        
    }
}