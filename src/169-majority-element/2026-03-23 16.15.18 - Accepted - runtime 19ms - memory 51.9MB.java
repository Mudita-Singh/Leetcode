import java.util.*;

class Solution {
    public int majorityElement(int[] nums) {

        HashMap<Integer , Integer>  map = new HashMap<>();

        int max = 0;
        int key = 0;

        for(int i = 0 ; i < nums.length ; i++){
            map.put(nums[i] , map.getOrDefault(nums[i] , 0) + 1);

            if(map.get(nums[i]) > max){
                max = map.get(nums[i]);
                key = nums[i];
            }
        }

        /*int max = 0;
        int key = 0;

        for(Map.Entry< Integer , Integer> m : map.entrySet()){

            if(m.getValue() > max){
                max = m.getValue();
                key = m.getKey();

            }
        }*/

        return key;
        
    }
}