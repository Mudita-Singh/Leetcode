import java.util.*;

class Solution {
    public int minFlipsMonoIncr(String s) {

        int ones =0;
        int flip =0;
    
        for(char ch : s.toCharArray()){
            if(ch == '1')ones++;
            else flip++;

            flip = Math.min(flip , ones);
        }

        return flip;
        
    }
}