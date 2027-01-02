import java.util.*;

class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        

        int minlandfinish = Integer.MAX_VALUE;

        for(int i=0; i < landStartTime.length ; i++){
            minlandfinish = Math.min( minlandfinish , landStartTime[i] + landDuration[i]);
        }

        int finish1 = Integer.MAX_VALUE;

        for(int i =0 ; i < waterStartTime.length ;i++){
            finish1 = Math.min (finish1 , Math.max(minlandfinish , waterStartTime[i]) +waterDuration[i]);

        }

        int minwaterfinish = Integer.MAX_VALUE;

        for(int i = 0 ; i< waterStartTime.length ; i++){
            minwaterfinish = Math.min(minwaterfinish , waterStartTime[i] + waterDuration[i]);
        }

        int finish2 = Integer.MAX_VALUE;

        for(int i =0 ; i < landStartTime.length ; i++){

            finish2 = Math.min(finish2  , Math.max(landStartTime[i] , minwaterfinish) + landDuration[i]) ;

        }

        return Math.min(finish1 , finish2); //O(n+m);
    }
}