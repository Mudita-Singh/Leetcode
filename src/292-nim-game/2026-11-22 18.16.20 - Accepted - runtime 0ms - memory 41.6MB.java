import java.util.*;

class Solution {
    public boolean canWinNim(int n) {

        /*Boolean[][] dp = new Boolean[n+1][2];

        return game(n , true , dp);      
    }

     boolean game(int n, boolean myTurn , Boolean[][] dp) {

       if(n == 0){
        return !myTurn;
       }
       int t = myTurn ? 1 : 0; 

       boolean turn = !myTurn;

       if(dp[n][t] != null){
        return dp[n][t];
       }

       if(myTurn){
        boolean ans = game(n-1 , turn , dp);
        if(n>=2) ans =  ans || game(n-2 , turn, dp);
        if(n>=3) ans = ans || game(n-3 , turn, dp);
        return dp[n][t] = ans;
        
       }else{
        boolean ans = game(n-1 , turn , dp);
        if(n>=2) ans = ans && game(n-2 , turn , dp);
        if(n>=3) ans = ans && game(n-3 , turn , dp);
        return dp[n][t]= ans;
       }

       //return ans;*/

       return n%4 != 0;
    }
}