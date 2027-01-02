import java.util.*;

class Solution {
    public boolean isPerfectSquare(int num) {

        /*int n = (int)Math.sqrt(num);
        if(n * n == num)return true;
        else return false;
        */

        long left =0;
        long right = num;

        while(left <= right){
            long mid = left + (right-left)/2;
            long sq = mid*mid;

            if(sq == num){
                return true;
            }else if(sq > num){
                right = mid-1;
            }else{
                left = mid+1;
            }
        }

        return false;
        
    }
}