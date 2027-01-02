import java.util.*;

class Solution {
    public int minimumCost(int[] cost) {

        int sum =0;
        int count =0;
        Arrays.sort(cost);

        for(int i= cost.length-1 ; i >= 0 ;i--){
            count++;
            if(count == 3){
                count =0;
                continue;
            }

            sum += cost[i];
        }

        return sum;
        
    }
}