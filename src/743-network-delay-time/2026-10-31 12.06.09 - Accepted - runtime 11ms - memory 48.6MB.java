import java.util.*;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        ArrayList<ArrayList<int[]>> list = new ArrayList<>();

        for(int i=0 ; i<=n ; i++){
            list.add(new ArrayList<>());
        }

        for(int[] edge : times){
            int u = edge[0] , v = edge[1] , w = edge[2];

            list.get(u).add(new int[] {v , w});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b)-> a[1]-b[1]);
        pq.add(new int[]{k ,0});
        int[] dist = new int[n+1];
        Arrays.fill(dist , Integer.MAX_VALUE);
        dist[k] = 0;
       

        while(!pq.isEmpty()){
            int[] arr = pq.poll();
            int node = arr[0];
            int distance = arr[1];

            if(distance > dist[node])continue;

            for(int i=0 ; i<list.get(node).size(); i++){
                int[] edge = list.get(node).get(i);
                int nextNode = edge[0];
                int weight = edge[1];

                if(distance + weight < dist[nextNode]){
                    dist[nextNode] = distance + weight;
                    pq.add(new int[]{nextNode , dist[nextNode]});
                }
            }

        }
         int max = 0;

        for(int i=1 ; i<=n ; i++){
            if(dist[i] == Integer.MAX_VALUE)return -1;
            max = Math.max(max , dist[i]);
        }

        return max;       
    }
}