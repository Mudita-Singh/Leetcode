import java.util.*;

class Solution {
    public int findContentChildren(int[] g, int[] s) {

        int n = g.length;
        int m = s.length;

        int i=0 , j=0;

        Arrays.sort(g);
        Arrays.sort(s);

        while(i < m && j< n){
            if(s[i] >= g[j]){
                j++;
            }
            i++;
        }

        return j;
        
    }
}