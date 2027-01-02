import java.util.*;

class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        dfs(ans , list , graph , 0);   

        return ans;
        
    }

    void dfs(List<List<Integer>> ans , List<Integer> list , int[][] graph , int curr){

        list.add(curr);

        if(curr == graph.length-1){
            ans.add(new ArrayList<>(list));
        }

        for(int i=0 ; i<graph[curr].length ;i++){
            int j = graph[curr][i];
            dfs(ans ,list , graph , j);
        }

        list.remove(list.size()-1);
    }
   
}