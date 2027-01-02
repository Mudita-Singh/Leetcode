import java.util.*;

class Solution {
    public int[] findRedundantConnection(int[][] edges) {

        DSU dsu = new DSU(edges.length+1);

        for(int[] edge : edges){

            int a = edge[0];
            int b = edge[1];

            if( dsu.find(a) == dsu.find(b)){
                return new int[] {a ,b};
            }else{
                dsu.union(a,b);
            }

        }

        return new int[] {-1 ,-1};
        
    }  
}

class DSU{
    int[] rank;
    int[] parent;

    DSU(int v){
        rank = new int[v];
        parent = new int[v];

        for(int i=0; i < v ; i++){
            rank[i] =0;
            parent[i] =i;
        }
    }

    int find(int a){
        if(parent[a] == a)return a;

        return parent[a] = find(parent[a]); 
    }

    void union(int a , int b){
        int pa = find(a);
        int pb = find(b);

        if(pa == pb) return ;
        if(rank[pa] > rank[pb]){
            parent[pb] = pa;
        }else if(rank[pb] > rank[pa]){
            parent[pa] =pb;
        }else{
            parent[pa] = pb;
            rank[pb]++;
        }
        
    }
}