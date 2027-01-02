import java.util.*;

class Solution {
    public boolean isPrefixString(String s, String[] words) {

        StringBuilder sb = new StringBuilder();
        //if(s.length() < words[0].length())return false;
        

        for(String str : words){
            sb.append(str);
            //if(sb.start
            //if(sb.length() > s.length())return false;
            if(sb.toString().equals(s))return true;
        }

       // if(sb.toString().startsWith(s))return true;
        return false;
        
    }
}