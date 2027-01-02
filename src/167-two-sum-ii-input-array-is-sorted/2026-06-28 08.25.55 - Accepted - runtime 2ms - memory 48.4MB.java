import java.util.*;

class Solution {
    public int[] twoSum(int[] numbers, int target) {

        // HashMap<Integer , Integer> map = new HashMap<>();

        // for(int i=0; i<numbers.length ;i++){
        //     int num = target - numbers[i];
        //     if(map.containsKey(num)){
        //         return new int[] {map.get(num)+1 , i+1};
        //     }

        //     map.put(numbers[i] , i);
        // }

        // return new int[] {-1 , -1};

        int left = 0 , right = numbers.length-1;

        while(left < right){
            int sum = numbers[left] + numbers[right];

            if(sum == target) return new int[] {left+1 , right+1};
            if(sum < target){
                left++;
            }else{
                right--;
            }


        }

        return new int[] {-1 ,-1};

    }
}