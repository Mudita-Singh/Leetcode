import java.util.*;

class Solution {
    public boolean rotateString(String s, String goal) {

        /*if(s.length() != goal.length()) return false;

        int i = 0;
      
        while(i < s.length()){

            StringBuilder str = new StringBuilder();

            char a = s.charAt(0);

            str.append(s.substring(1));
            str.append(a);

            s = str.toString();

            if(s.equals(goal)) return true;
            i++;

        }

        return false;*/

        return s.length() == goal.length() && (s+s).contains(goal);


        
    }
}