import java.util.*;

class Solution {
    public String replaceDigits(String s) {

        StringBuilder sb = new StringBuilder();
        int i=0;

        while(i<s.length() -1){
            int num = s.charAt(i+1)-'0';
            char ch = (char)(s.charAt(i) + num);
            sb.append(s.charAt(i));
            sb.append(ch);
            i+=2;

        }
        if(s.length()%2 != 0)sb.append(s.charAt(i));
        

        return sb.toString();
        
    }
}