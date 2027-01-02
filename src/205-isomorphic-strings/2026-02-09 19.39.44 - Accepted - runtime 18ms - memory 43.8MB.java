import java.util.*;

class Solution {
    public boolean isIsomorphic(String s, String t) {

        if(s.length() != t.length()) return false;

        HashMap<Character , Character> map = new HashMap<>();

        int n = 0;
        char ch1 ;
        char ch2 ;

        while(n != s.length()){
            ch1 = s.charAt(n);
            ch2 = t.charAt(n);

            if(map.containsKey(ch1) && map.get(ch1) != ch2){

                return false;

            }else{
                if(!map.containsKey(ch1) && map.containsValue(ch2)){
                    return false;
                }
                map.put(ch1 , ch2);
            }

            n++;
        }

        return true;
        
    }
}