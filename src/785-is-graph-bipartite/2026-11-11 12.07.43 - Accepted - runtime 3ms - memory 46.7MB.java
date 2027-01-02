import java.util.*;

class Solution {
    public boolean isBipartite(int[][] graph) {

        int n = graph.length;

        DSU dsu = new DSU(n);

        for(int i=0 ; i<n ;i++){
            for(int j : graph[i]){
                
                if(dsu.find(i) == dsu.find(j))return false;

                dsu.union(i , j+n);
                dsu.union(j , i+n);
            }
        }

        return true;      
    }

    class DSU{
        int[] parent;
        int[] rank;

        DSU(int n){
            parent = new int[2*n];
            rank = new int[2*n];

            for(int i=0 ; i<parent.length ;i++){
                parent[i] = i;
                rank[i] = 0;

            }
        }

        int find(int a ){
            if(parent[a] == a)return a;
            return parent[a] = find(parent[a]);
        }

        void union(int a , int b){
            int pa = find(a);
            int pb = find(b);

            if(pa == pb)return;
            else if(rank[pa]>rank[pb]){
                parent[pb] = pa;
            }else if(rank[pb]>rank[pa]){
                parent[pa] = pb;
            }else{
                parent[pb] = pa;
                rank[pa]++;
            }
        }
    }
}