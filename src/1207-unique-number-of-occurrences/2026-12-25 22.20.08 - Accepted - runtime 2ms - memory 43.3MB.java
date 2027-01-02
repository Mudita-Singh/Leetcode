import java.util.*;

class Solution {
    public boolean uniqueOccurrences(int[] arr) {

        boolean[] count = new boolean[1001];
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int i=0 ; i<arr.length ; i++){
            int num = arr[i];
            map.put(num , map.getOrDefault(num , 0)+1);
        }

        for(Map.Entry<Integer , Integer> m: map.entrySet()){
            if(count[m.getValue()] == true)return false;
            else count[m.getValue()] = true;
        }

        return true;
        
    }
}