import java.util.*;

class Solution {

    public int jump(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);

        return solve(nums, 0, dp);
    }

    int solve(int[] nums, int idx, int[] dp) {

        if (idx >= nums.length - 1) {
            return 0;
        }

        if (dp[idx] != -1) {
            return dp[idx];
        }

        int mini = Integer.MAX_VALUE;

        for (int i = 1; i <= nums[idx]; i++) {

            int jumps = solve(nums, idx + i, dp);

            if (jumps != Integer.MAX_VALUE) {
                mini = Math.min(mini, jumps + 1);
            }
        }

        return dp[idx] = mini;
    }
}