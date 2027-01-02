import java.util.*;

class Solution {

    long base = 10007;
    long mod = 1000000007;

    public int smallestUniqueSubarray(int[] nums) {
        int left= 1;
        int right = nums.length;
        int ans = nums.length;

        while(left <= right){
            int mid = left+ (right-left)/2;
            if(isPossible(mid , nums)){
                ans = mid;
                right = mid-1;
            }else{
                left = mid+1;
            }
        }

        return ans;      
    }

    boolean isPossible(int k  , int[] nums){
        int n = nums.length;
        HashMap<Long , Integer> map = new HashMap<>();

        long hash = 0;
        long power = 1;

        // first window
        for(int i=0 ; i<k ; i++){
            hash  = (hash*base + nums[i])%mod;
            //calculate base*(k-1)
            if(i < k-1){
                power = (power*base) % mod;
            }
        }

        map.put(hash , 1);

        for(int i=k; i<n ; i++){
            //remove from left
            hash = (hash- nums[i-k]*power %mod + mod) %mod;
            hash = (hash*base + nums[i])%mod;

            map.put(hash , map.getOrDefault(hash , 0)+ 1);
        }

        for(int val : map.values()){
            if(val == 1){
                return true;
            }
        }

        return false;
    }
}

