import java.util.*;

class Solution {
    public boolean checkString(String s) {

        boolean a = true;

        for(int i=0; i<s.length() ;i++){
            char ch = s.charAt(i);
          
            if(ch == 'b' && a == true){
                a = false;
            }else if(ch == 'a' && a == false){
                return false;
            }else if(ch == 'b' && a == false){
                continue;
            }
        }

        return true;
        
    }
}