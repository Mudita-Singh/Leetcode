import java.util.*;

class Solution {
    public String[] sortPeople(String[] names, int[] heights) {

        Integer[] idx = new Integer[names.length];

        for(int i=0 ;i<names.length ; i++){
            idx[i] = i;
        }

        Arrays.sort(idx , (a, b)->heights[b]-heights[a]);

        String[] arr = new String[names.length];

        for(int i=0 ; i<arr.length ; i++){
            arr[i] = names[idx[i]];
        }

        return arr;
        
    }
}