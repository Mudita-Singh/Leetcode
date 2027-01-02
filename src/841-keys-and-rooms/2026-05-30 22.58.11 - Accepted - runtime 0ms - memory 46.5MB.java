import java.util.*;

class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {

        boolean[] vis = new boolean[rooms.size()];

        dfs(rooms , vis , 0);

        for(int i=0; i<vis.length ;i++){
            if(vis[i] == false){
                return false;
            }
        }

        return true;
        
    }

    boolean[] dfs(List<List<Integer>> rooms , boolean[] vis , int src){

        vis[src] = true;

        for(int i=0 ; i < rooms.get(src).size() ;i++){
            int edge = rooms.get(src).get(i);
            if(vis[edge] == false){
                dfs(rooms , vis , edge);
            }
        }

        return vis;


    }
}