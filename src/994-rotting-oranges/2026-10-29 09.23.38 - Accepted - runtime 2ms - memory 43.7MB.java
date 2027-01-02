import java.util.*;

class Solution {
    public int orangesRotting(int[][] grid) {

        int count =0;
        //boolean[][] visited = new boolean[grid.length][grid[0].length];
        int[][] dist ={{0 , 1} , {1 , 0} , {-1 , 0} , {0 , -1}};
        int fresh = 0;

        Queue<int[]> q = new LinkedList<>();
        
        for(int i=0 ; i<grid.length ; i++){
            for(int j=0 ; j<grid[0].length ;j++){
                if(grid[i][j] == 2){
                    q.add(new int[] {i , j});
                }else if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }
    
        while(!q.isEmpty() && fresh > 0){
            int size = q.size();

            for(int i=0 ; i<size ; i++){
                int[] arr = q.poll();
                int a = arr[0];
                int b = arr[1];

                for(int j =0 ; j<4 ; j++){
                    int s = a + dist[j][0];
                    int d = b + dist[j][1];

                    if(s >=0 && d>= 0 && s<= grid.length-1 && d<= grid[0].length-1 && grid[s][d] == 1){
                       
                        grid[s][d] = 2;
                        fresh--;
                        q.add(new int[] {s ,d});
                    }


                }
            }

            count++;
        }

       

        if(fresh == 0) return count;
        else return -1;
        
    }
}