import java.util.*;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        boolean[] vis = new boolean[numCourses];
        boolean[] rec = new boolean[numCourses];

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for(int i =0 ; i < numCourses ; i++){
            list.add(new ArrayList<>());
        }

        for(int[] edge : prerequisites){
            list.get(edge[1]).add(edge[0]);
        }

        for(int i=0; i < list.size() ; i++){

            if(!vis[i]){
                if(!dfs(list , rec , vis , i)) return false; 
            }

        }

        return true;

        
    }

    boolean dfs(ArrayList<ArrayList<Integer>> edges ,boolean[] rec , boolean[] vis , int curr){

        vis[curr] =true;
        rec[curr] =true;

        for(int i=0 ; i < edges.get(curr).size() ;i++){
            int edge = edges.get(curr).get(i);

            if(rec[edge]) return false;

            if(!vis[edge]){
                if(!dfs(edges ,rec , vis , edge))return false;
              
            }
        }

        rec[curr] = false;

        return true;

    }
}