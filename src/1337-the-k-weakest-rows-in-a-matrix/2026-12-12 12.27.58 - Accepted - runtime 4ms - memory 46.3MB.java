import java.util.*;

class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {

        /*int[][] ans = new int[mat.length][2];

        for(int i=0; i<mat.length ; i++){
            int count = 0;
            for(int j=0 ; j<mat[i].length ;j++){
                if(mat[i][j] == 1)count++;

            }
            ans[i][0] = count;
            ans[i][1] = i;
        }

        Arrays.sort(ans , (a, b) -> {
            if(a[0] != b[0]){
                return a[0]-b[0];
            }else{
                return a[1]-a[1];
            }
        });

        int[] res = new int[k];

        for(int i=0 ; i<k  ;i++){
            res[i] = ans[i][1];
        }

        return res;*/

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) ->{
            if(a[0] != b[0])return a[0] - b[0];
            else return a[1] - b[1];
        });

        for(int i=0  ; i<mat.length ; i++){
            int count=0;
            for(int j=0 ; j<mat[i].length ; j++){
                if(mat[i][j] == 1)count++;
            }

            pq.add(new int[] {count , i});
        }

        int[] ans = new int[k];

        for(int i=0 ;i<k ; i++){
            ans[i] = pq.poll()[1];
        }

        return ans;
        
    }
}