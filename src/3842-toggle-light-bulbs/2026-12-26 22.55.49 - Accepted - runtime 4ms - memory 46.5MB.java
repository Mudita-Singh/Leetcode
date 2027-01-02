import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] arr = new boolean[101];

        for(int i=0 ;i<bulbs.size() ; i++){
            int num = bulbs.get(i);
            if(arr[num])arr[num] = false;
            else arr[num] = true;
        }

        List<Integer> list = new ArrayList<>();
        
        for(int i=0 ; i<arr.length ; i++){
            if(arr[i])list.add(i);
        }
        Collections.sort(list);

        return list;
        
    }
}