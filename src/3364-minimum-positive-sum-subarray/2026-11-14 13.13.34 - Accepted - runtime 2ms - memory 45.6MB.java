import java.util.*;

class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {

        int[] prefix = new int[nums.size()+1];
        int n = nums.size();
        //prefix[0] = nums.get(0);

        for(int i=0 ; i<n ; i++){
            prefix[i+1] = prefix[i] + nums.get(i);
    }

        int min = Integer.MAX_VALUE;

        for(int len = l ; len <= r ;len++){
            for(int end = len ; end <= n ; end++){
                int sum = prefix[end] - prefix[end-len];

                if(sum > 0){
                    min = Math.min(min , sum);
                }
            }

        }

      if(min != Integer.MAX_VALUE)return min;
      else return -1;
        
    }
}