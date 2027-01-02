import java.util.*;

class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        Queue<int[]> q = new LinkedList<>();

        int value = image[sr][sc];

        if(value == color)return image;

        q.add(new int[]{sr ,sc});
        image[sr][sc] = color;

        int[][] dis = {{1 , 0} , {0 , 1} , {-1 , 0} , {0 ,-1}};

        while(!q.isEmpty()){
            int[] arr = q.poll();
            int src = arr[0];
            int dst = arr[1];

            for(int i=0 ;i<4 ;i++){
                int s = src+ dis[i][0];
                int d = dst+ dis[i][1];

                if(s >= 0 && d >= 0 && s <= image.length-1 && d <= image[0].length-1 && image[s][d] == value){
                    image[s][d] = color;
                    q.add(new int[] {s , d});
                }
            }
          }
        

        return image;
        
    }
}