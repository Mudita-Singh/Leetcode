import java.util.*;

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        // keep the interval that finishes first , therefore we will sort the array first
        // Every time we find another interval that starts after the last one ends , keep it

        Arrays.sort(intervals , (a,b) -> a[1] - b[1]);

        int end = intervals[0][1] ;
        int count =1;

        for(int i=1 ; i<intervals.length ; i++){

            if(intervals[i][0] >= end){
                count++;
                end = intervals[i][1];
            }

        }

        return intervals.length -count;
        
    }
}