import java.util.*;

class Solution {
    public int numberOfSpecialChars(String word) {

        boolean[] arr = new boolean[26];
        int count=0;

        for(int i =0; i < word.length() ;i++){
            char ch = word.charAt(i);
            if(Character.isUpperCase(ch)){
                arr[ch-'A']= true;
            }
        }


        for(int i =0 ; i < word.length() ;i++){
            char ch = word.charAt(i);

            if(Character.isLowerCase(ch) && arr[ch-'a'] == true){
                count++;
                arr[ch -'a'] = false;
            }
        }

        return count;
        
    }
}