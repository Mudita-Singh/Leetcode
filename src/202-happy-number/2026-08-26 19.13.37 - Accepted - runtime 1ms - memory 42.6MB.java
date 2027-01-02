import java.util.*;

class Solution {
    public boolean isHappy(int n) {

        int digit = 0 , num =0;
        //if(n < 10)return false;

        HashSet<Integer> set = new HashSet<>();

        while(n != 1 ){

            if(set.contains(n)) return false;
            set.add(n);

            while(n != 0){
                digit = n%10;
                num = num + (int)Math.pow(digit , 2);
                n = n/10;
            }

            
           

            n = num;
            num = 0;
            digit = 0;
         

        }

        if(n == 1)return true;
        else return false;
    }
}