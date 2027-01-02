import java.util.*;

class Solution {
    public int findCircleNum(int[][] isConnected) {

        boolean[] vis = new boolean[isConnected.length];
        int ans=0;
        
        for(int i=0; i< isConnected.length ;i++){
            if(!vis[i]){
                dfs(isConnected , vis  , i);
                ans++;
            }
        }
        return ans;
        
    }

    void dfs(int[][] graph , boolean[] vis , int src ){
        vis[src] = true;

        for(int i=0 ; i < graph[src].length ;i++){
            int edge =0;
        
            if (graph[src][i] == 1 && !vis[i]){
                
                dfs(graph , vis , i);
              
            }
        }

    }
}