import java.util.*;

class Solution {
    public int longestPalindromeSubseq(String s) {

        StringBuilder sb1 = new StringBuilder(s);
        StringBuilder sb2 = new  StringBuilder(s).reverse();  // modifies same sb object

        int n = sb1.length();
        int m = sb2.length();
       
        int[][] t = new int[n+1][m+1];

        for(int i=1 ; i<= n ;i++){
            for(int j=1 ; j<= m ;j++){
                if(sb1.charAt(i-1) == sb2.charAt(j-1)){

                    t[i][j] = 1+ t[i-1][j-1];

                }else{
                    t[i][j] = Math.max(t[i-1][j] , t[i][j-1]);
                }
            }
        }

        return t[n][m];
        
    }
}