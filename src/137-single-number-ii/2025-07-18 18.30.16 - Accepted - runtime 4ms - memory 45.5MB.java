import java.util.*;

class Solution {
    public int singleNumber(int[] nums) {

        int sum ;
        int result = 0;

        for(int i =0; i<32 ; i++){

        sum= 0;

        for(int n : nums){
            if( ((n >> i)& 1) == 1){
                sum++;
            }
        }

        if(sum%3 != 0){
            result = result | (1 << i);

        }
        }
        return result;
    }
}