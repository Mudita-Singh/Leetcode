import java.util.*;

class Solution {
    public int longestPalindrome(String s) {

        HashMap<Character , Integer> map = new HashMap<>();

        for(int i=0; i<s.length() ; i++){
            char ch = s.charAt(i);
            map.put(ch , map.getOrDefault(ch , 0)+1);
        }

        int count=0;
        boolean odd = false;

        for(Map.Entry<Character , Integer> m : map.entrySet()){
            if(m.getValue() % 2 == 0){
                count += m.getValue();
            }else{
                count += m.getValue()-1;
                odd = true;
            }
        }    

        if(odd)return count+1;
        else return count;  
    }
}