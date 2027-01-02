import java.util.*;

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for(int i=0 ; i<n ;i++){
            list.add(new ArrayList<>());
        }

        for(int i=0 ; i<edges.length ;i++){
            int src = edges[i][0];
            int dst = edges[i][1];

            list.get(src).add(dst);
            list.get(dst).add(src);
        }

        boolean[] vis = new boolean[n];

        return path( vis , list , source , destination);
        
    }

    boolean path( boolean[] vis ,ArrayList<ArrayList<Integer>> list , int src , int dst){

        if(src == dst){
            return true;
        }

        vis[src] = true;

        for(int i=0; i< list.get(src).size() ;i++){

            int edge = list.get(src).get(i);

            if(vis[edge] == false){
                vis[edge] = true;
                if(path(vis , list , edge , dst) == true) return true;

            }

        }

        return false;
    }
}