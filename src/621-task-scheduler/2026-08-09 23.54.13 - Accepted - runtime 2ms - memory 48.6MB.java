import java.util.*;

class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];

        for(int task : tasks){
            freq[task-'A']++;
        }

        int maxFreq =0 , freqCount =0;

        for(int f : freq){
            maxFreq = Math.max(f , maxFreq);
            
        }

        for(int f : freq){
            if(f == maxFreq){
                freqCount++;
            }
        }

        int ans = (maxFreq-1)*(n+1)+freqCount;
        return Math.max(tasks.length , ans);
    }
}