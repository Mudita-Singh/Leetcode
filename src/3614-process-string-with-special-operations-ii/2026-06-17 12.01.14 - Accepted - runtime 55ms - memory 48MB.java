import java.util.*;

class Solution {
    public char processStr(String s, long k) {
        //StringBuilder sb =  new StringBuilder();

        long length = 0;
    
        for(int i=0 ;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isLetter(ch)){
                length++;
            }else if(ch == '*' && length !=0){
                length--;
            }else if(ch == '#'){
                length *= 2;
            }
        }

        if(k >= length) return '.';

        for (int i = s.length() - 1; i >= 0; i--){
            char ch = s.charAt(i);

            if(Character.isLetter(ch)){
                if(k==length-1){
                    return ch;
                }
                length--;
            }
            else if(ch == '#'){
                long prevlen = length/2;
                if(k >= prevlen){
                    k -= prevlen;
                }
                length = prevlen;
            }
            else if(ch == '%'){
                k = length -1 -k;
            }
            else if(ch == '*'){
                length++;
            }
        }

        return'.';
    }
}