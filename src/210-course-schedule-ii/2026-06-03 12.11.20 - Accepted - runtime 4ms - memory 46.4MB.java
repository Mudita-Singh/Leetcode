import java.util.*;

class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        boolean[] vis = new boolean[numCourses];
        boolean[] rec = new boolean[numCourses];

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        ArrayList<Integer> ans = new ArrayList<>();

        for(int i =0 ; i < numCourses ; i++){
            list.add(new ArrayList<>());
        }

        for(int i =0 ; i < prerequisites.length ;i++){

            int u = prerequisites[i][0];
            int v = prerequisites[i][1];

            list.get(v).add(u);

        }

        for(int i=0 ; i<list.size() ; i++){
            if(!vis[i]){
                if(dfs(list , ans  ,vis , rec , i)) return new int[0];
            }
        }

        Collections.reverse(ans);

        int[] result = new int[ans.size()];

        for(int i=0 ; i < ans.size() ;i++){
            result[i] = ans.get(i);
        }

        return result;
    }

    boolean dfs(ArrayList<ArrayList<Integer>> edges ,ArrayList<Integer> ans ,boolean[] vis , boolean[] rec , int curr){

        vis[curr] = true;
        rec[curr] = true;
      

        for(int i =0 ;i < edges.get(curr).size() ;i++){
            int edge = edges.get(curr).get(i);

            if(rec[edge]){
                return true;
            }
            if(!vis[edge]){
                if(dfs(edges , ans , vis , rec ,edge)) return true;
            }
          
        }

        rec[curr] = false;
        ans.add(curr);

        return false;

    }
}