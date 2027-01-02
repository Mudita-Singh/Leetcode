import java.util.*;

class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int max = Integer.MIN_VALUE;
        int ans =0;

        for(int pile : piles){
            max = Math.max(pile , max);
        }

        int start = 1 , end = max;

        while(start <= end){
            int mid = start +(end - start)/2;
            int i =0 ;
            long hr =0;

            while( i < piles.length){
                hr = hr + (long)Math.ceil((double)piles[i]/mid);
                i++;
                
            }

            if(hr <= h){
                ans =  mid;
                end = mid-1;
            }else {
                start = mid +1;
            }
        }

        return ans;
        
    }
}