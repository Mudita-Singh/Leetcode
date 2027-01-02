import java.util.*;

class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int num : stones){
            pq.add(num);
        }

        if(pq.size() == 1)return pq.peek();
        
        while(pq.size() > 1){
            int y = pq.poll();
            int x = pq.poll();

            if(x == y)continue;
            else{
                pq.add(y-x);
            }
        }

        if(pq.isEmpty()) return 0;
        else return pq.peek();
    }
}