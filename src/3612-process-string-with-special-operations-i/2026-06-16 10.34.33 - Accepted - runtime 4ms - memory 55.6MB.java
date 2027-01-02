import java.util.*;

class Solution {
    public String processStr(String s) {

        StringBuilder sb = new StringBuilder();

        for(int i=0 ;i<s.length() ;i++){
            char ch = s.charAt(i);

            if(Character.isLetter(ch)){
                sb.append(ch);
            }else if(!sb.isEmpty() && ch == '*'){
              sb.deleteCharAt(sb.length()-1);
            }else if(ch == '#'){
                String temp = sb.toString();
                sb.append(temp);
            }else{
                sb.reverse();
            }
        }

        return sb.toString();
        
    }
}