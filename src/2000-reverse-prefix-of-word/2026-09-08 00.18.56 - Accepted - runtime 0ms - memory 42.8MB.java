import java.util.*;

class Solution {
    public String reversePrefix(String word, char ch) {

        int i = -1;
        i = word.indexOf(ch);

        if(i == -1)return word;

        StringBuilder sb = new StringBuilder(word.substring(0 , i+1));
        sb.reverse();
        return sb.append(word.substring(i+1 , word.length())).toString(); 

    }
}