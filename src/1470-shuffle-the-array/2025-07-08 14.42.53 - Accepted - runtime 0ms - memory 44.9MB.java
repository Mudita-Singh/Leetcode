import java.util.*;

class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] arr = new int[2*n];
        
        for (int i =0 ; i<n ; i++){
           arr[2*i] = nums[i];          // 2*i gives even positions
           arr[2*i + 1 ]= nums[n+i];    // 2*i+1 gives even positions
        }
        return arr;
        
    }
}