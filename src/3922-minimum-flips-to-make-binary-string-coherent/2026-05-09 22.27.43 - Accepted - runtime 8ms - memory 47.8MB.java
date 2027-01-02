import java.util.*;

class Solution {
    public int minFlips(String s) {
        int i = 0;
        int count=0;
        int zero = 0;
        int one = 0 ;
        int len = s.length() - 1;

        while(i < s.length()){

            char ch = s.charAt(i);
            if(ch == '0'){
                zero++;
            }else{
                one++;
            }
            i++;
   
        }

        if(one == 0 || zero == 0)return 0;
        int allowone = one;
        int allzero = zero;

        if(one >= 1){
            allowone = one -1;
        }

        int cost= 0;
        int middle = one;

        if(s.charAt(0) == '0')cost++;
        if(s.charAt(len)== '0')cost++;
        if(s.charAt(0) == '1') middle--;
        if(s.charAt(len) == '1') middle --;

        int total = cost + middle;

        return Math.min( Math.min(total , allowone) , allzero);       
        
    }
}