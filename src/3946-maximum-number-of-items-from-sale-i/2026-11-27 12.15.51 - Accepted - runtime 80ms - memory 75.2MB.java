import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
          int n = items.length;
        int[] free = new int[n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && items[j][0] % items[i][0] == 0) {
                    free[i]++;
                }
            }
        }

        int[][] dp = new int[n + 1][budget + 1];

        for (int i = 1; i <= n; i++) {

            int price = items[i - 1][1];
            int bonus = free[i - 1];

            for (int j = 0; j <= budget; j++) {

                dp[i][j] = dp[i - 1][j];

                if (j >= price) {

                    dp[i][j] = Math.max(
                        dp[i][j],
                        dp[i - 1][j - price] + 1 + bonus
                    );

                    dp[i][j] = Math.max(
                        dp[i][j],
                        dp[i][j - price] + 1
                    );
                }
            }
        }

        return dp[n][budget];
    }
}