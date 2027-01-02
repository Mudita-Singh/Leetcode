import java.util.*;

class Solution {
    public int minCut(String s) {

        int n = s.length();

        int[][] t = new int[n+1][n+1];

        for(int[] row : t){
            Arrays.fill(row ,-1);
        }

        boolean[][] palin = new boolean[n][n];

        for (int i = 0; i < n; i++) {
           for (int j = i; j < n; j++) {
            palin[i][j] = isPalindrome(s, i, j);
            }
        }

        int i=0 , j=n-1;
        return solve(s , i , j ,t ,palin);
        
    }

    int solve(String s , int i ,int j , int[][] t , boolean[][] palin){
        if(i >= j)return 0;
        if(palin[i][j])return 0;

        if(t[i][j] != -1)return t[i][j];

        int ans =Integer.MAX_VALUE;

        // for(int k=i ;k < j ;k++){
        //     int temp = solve(s ,i , k ,t ,palin) + solve(s ,k+1 ,j ,t,palin) +1;

        //     ans = Math.min(ans ,temp);
        // }

        for (int k = i; k < j; k++) {

        if (palin[i][k]) {
        int temp = 1 + solve(s, k + 1, j, t, palin);
        ans = Math.min(ans, temp);
    }
}

        return t[i][j] = ans;
    }

    boolean isPalindrome(String s , int i ,int j){
        while(i<j){
            if(s.charAt(i) == s.charAt(j)){
                i++;
                j--;
            }else{
                return false;
            }
        }

        return true;
    }
}