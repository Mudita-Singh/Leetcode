import java.util.*;

class Solution {
    public int findTargetSumWays(int[] nums, int target) {

        int total =0;

        for(int i=0 ; i<nums.length ;i++){
            total += nums[i];
        }

        if(Math.abs(target) > total) return 0;

        int diff = (total+target)/2;
        if((total+target) % 2 != 0)return 0;

        int[][] t = new int[nums.length+1][diff+1];

        return subset(nums , diff , nums.length , t);
        
    }

    int subset(int[] nums ,int diff ,int n , int[][] t){

        for(int i=0 ; i<n+1 ; i++){
            t[i][0] = 1;
        }

        for(int i=1 ; i< n+1 ; i++){
            for(int j=0 ; j< diff+1 ;j++){
                if(nums[i-1] <= j){
                    t[i][j] = t[i-1][j-nums[i-1]] + t[i-1][j];
                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }

        return t[n][diff];

    }
}