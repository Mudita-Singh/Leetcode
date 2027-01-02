import java.util.*;

class Solution {
    public int maxAreaOfIsland(int[][] grid) {

        boolean[][] visited = new boolean[grid.length][grid[0].length]; 
        int count;
        int max =0;

        int[][] dist = {{0 , -1} , {-1 , 0} ,{0 ,1} ,{1 ,0}};

        for(int i=0 ;i<grid.length ;i++){
            for(int j=0 ; j<grid[0].length ;j++){
                if(!visited[i][j] && grid[i][j] == 1){
                    Queue<int[]> q = new LinkedList<>();
                    q.add(new int[] {i , j});
                    visited[i][j] = true;
                    count=1;

                    while(!q.isEmpty()){
                        int[] arr = q.poll();
                        int a = arr[0];
                        int b = arr[1];

                        for(int k=0 ; k<4 ;k++){
                            int s = a + dist[k][0];
                            int d = b + dist[k][1];

                            if(s>=0 && d>=0 && s<= grid.length-1 && d<= grid[0].length-1 && !visited[s][d] && grid[s][d] == 1){
                                visited[s][d] =  true;
                                q.add(new int[] {s, d});
                                count++;

                            }
                        }
                    }
                    max = Math.max(max , count);
                }
            }
        } 

        return max;
        
    }
}