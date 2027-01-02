import java.util.*;

class Solution {
    public int passwordStrength(String password) {

       // boolean[] arr = new boolean[4];

        HashSet<Character> lower = new HashSet<>();
        HashSet<Character> upper = new HashSet<>();
        HashSet<Character> digit = new HashSet<>();
        HashSet<Character> special = new HashSet<>();
        int ans =0;

        for(int i =0 ; i < password.length() ; i++){
             char ch = password.charAt(i);

            if(Character.isDigit(ch)){
               digit.add(ch);
            }else if(Character.isLetter(ch) && Character.isUpperCase(ch)){
                upper.add(ch);
                
            }else if(Character.isLetter(ch) && Character.isLowerCase(ch)){
                lower.add(ch);
            }else{
                special.add(ch);
            }
        }

        ans += lower.size()*1;
        ans += upper.size()*2;
        ans += digit.size()*3;
        ans += special.size()*5;

        return ans;       
    }
}