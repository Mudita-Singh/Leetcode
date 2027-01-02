import java.util.*;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String , Integer> map = new HashMap<>();

        for(int i=0 ; i<arr.length ; i++){
            String s = arr[i];
            map.put(s , map.getOrDefault(s, 0)+1);
        }

        int count=1;

        for(int i=0 ; i<arr.length ; i++){
            if(map.get(arr[i]) == 1 && count == k){
                return arr[i];
            }else if(map.get(arr[i]) == 1){
                count++;
            }
        }

        return "";
        
    }
}