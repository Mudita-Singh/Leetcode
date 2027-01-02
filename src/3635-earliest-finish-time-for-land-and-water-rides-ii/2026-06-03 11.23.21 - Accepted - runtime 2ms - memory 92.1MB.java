import java.util.*;

class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {

        int minlandtime = Integer.MAX_VALUE;

        for(int i=0; i<landStartTime.length ; i++){
            minlandtime = Math.min(minlandtime , landStartTime[i] + landDuration[i]);
        }

        int finish1 = Integer.MAX_VALUE;

        for(int i=0 ; i<waterStartTime.length ; i++){
            finish1 = Math.min(finish1 , Math.max(minlandtime , waterStartTime[i]) + waterDuration[i]);
        }

        int minwatertime = Integer.MAX_VALUE;

        for(int i=0 ; i < waterStartTime.length ; i++){
            minwatertime = Math.min(minwatertime ,waterStartTime[i] + waterDuration[i]);
        }

        int finish2 = Integer.MAX_VALUE;
        
        for(int i=0 ; i< landStartTime.length ; i++){
            finish2 = Math.min(finish2 , Math.max(minwatertime , landStartTime[i])+landDuration[i]);
        }

        return Math.min(finish1 , finish2);
    }
}