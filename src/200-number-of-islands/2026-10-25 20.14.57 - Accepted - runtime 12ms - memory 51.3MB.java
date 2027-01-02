import java.util.*;

class Solution {
    public int numIslands(char[][] grid) {

        int[][] dist = {{0 , 1} , {1 , 0} , {-1 , 0} , {0 , -1}};

        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int count=0;

        for(int i=0 ;i<grid.length ; i++){
            for(int j=0 ; j<grid[0].length ;j++){
                if(grid[i][j] == '1' && !visited[i][j]){

                    count++;
                    visited[i][j] = true;

                    Queue<int[]> q = new LinkedList<>();

                    q.add(new int[] {i , j});

                    while(!q.isEmpty()){
                        int[] arr = q.poll();
                        int src = arr[0];
                        int dst = arr[1];

                        for(int k=0 ; k<4 ; k++){
                            int s = src + dist[k][0];
                            int d = dst + dist[k][1];

                            if(s >=0 && d>=0 && s<= grid.length-1 && d<= grid[0].length-1 && !visited[s][d] && grid[s][d] == '1'){
                                visited[s][d] = true;
                                q.add(new int[] {s , d});
                            }
                        }
                    }


                }
            }
        }

        return count;
    }
}