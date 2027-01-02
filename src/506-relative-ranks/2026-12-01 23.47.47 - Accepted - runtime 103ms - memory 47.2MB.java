import java.util.*;

class Solution {
    public String[] findRelativeRanks(int[] score) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b)->(b-a));
        String[] ans = new String[score.length];
        
        for(int n : score){
            pq.add(n);
        }
        int rank = 1;

        while(!pq.isEmpty()){
            int n = pq.poll();
            for(int i=0 ; i<score.length ;i++){
                if(score[i] == n){
                    if(rank == 3){
                        ans[i] ="Bronze Medal";
                    }else if(rank == 2){
                        ans[i] = "Silver Medal";
                    }else if(rank == 1){
                        ans[i] = "Gold Medal";
                    }else{
                       ans[i] = String.valueOf(rank);
                    }
                }
            }
            rank++;
        }

        return ans;
        
    }
}