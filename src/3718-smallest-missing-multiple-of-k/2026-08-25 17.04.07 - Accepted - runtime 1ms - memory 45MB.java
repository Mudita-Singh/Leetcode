import java.util.*;

class Solution {
    public int missingMultiple(int[] nums, int k) {

        HashSet<Integer> set = new  HashSet<>();

        int max =0 , product=0;

        for(int num:nums){
            if(num % k == 0){
                set.add(num);
            }

            if(num > max){
                max = num;
            }
        }

        for(int i=1 ; i<=max ;i++){
            product = product+k;
            if(!set.contains(product)){
                return product;
            }
        }

        return product+k;

        
    }
}