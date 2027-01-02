import java.util.*;

class Solution {
    public String sortVowels(String s) {

        ArrayList<Character> list = new ArrayList<>();

        for(int i=0 ; i<s.length() ;i++){
            char ch = s.charAt(i);
            if(isVowel(ch)){
                list.add(ch);

            }
        }

        Collections.sort(list);

        char[] str = s.toCharArray();
        int k=0;

        for(int i=0 ; i<s.length() ;i++){
            if(isVowel(str[i])){
                str[i] = list.get(k++);
            }

        }

        return String.valueOf(str);

    }

    boolean isVowel(char ch){
        if(ch == 'A' || ch == 'E' ||ch == 'I' ||ch == 'O' ||ch == 'U' ||ch == 'a' ||ch == 'e' ||ch == 'i' ||ch == 'o' ||ch == 'u'){
            return true;
        }
        return false;
    }
}