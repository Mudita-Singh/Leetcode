import java.util.*;

class Solution {

    static int MOD = 1000000007;
    public int assignEdgeWeights(int[][] edges) {

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for(int i=0 ; i<= edges.length +1 ;i++){
            list.add(new ArrayList<>());
        }

        for(int i=0 ; i<edges.length ;i++){
            int u = edges[i][0];
            int v = edges[i][1];

            list.get(u).add(v);
            list.get(v).add(u);
        }

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[] {1,0});

        boolean[] vis = new boolean[edges.length +2];

        vis[1] = true;

        int maxdepth = 0;

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int node = curr[0];
            int depth = curr[1];

            maxdepth =  Math.max(maxdepth ,depth);

            for(int neigh : list.get(node)){
                if(!vis[neigh]){
                    vis[neigh] = true;
                    q.add(new int[] {neigh , depth+1});
                }
            } 
        }

        int ans=1;

        for(int i=1 ; i < maxdepth ;i++){
            ans = (ans*2) % MOD;
        } 

        return ans;       
    }
}