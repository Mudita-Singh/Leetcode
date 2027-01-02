import java.util.*;

class Solution {
    public String reverseByType(String s) {
        int start = 0;
        int end = s.length()-1;
        char[] arr = s.toCharArray(); 

        // letter reverse
        while(start < end){
            char ch1 = s.charAt(start);
            char ch2 = s.charAt(end);
            if( Character.isLetter(ch1) && Character.isLetter(ch2)){
                arr[start] = s.charAt(end);
                arr[end] = s.charAt(start);
                start++;
                end--;
                
            }else if(!Character.isLetter(ch1)){
                start++;
            }else{
                end--;
            }
        }

        // special character reverse
        start = 0;
        end = s.length()-1;
        while(start < end){
            char ch1 = s.charAt(start);
            char ch2 = s.charAt(end);
            if( !Character.isLetter(ch1) && !Character.isLetter(ch2)){
                arr[start] = s.charAt(end);
                arr[end] = s.charAt(start);
                start++;
                end--;
                
            }else if(Character.isLetter(ch1)){
                start++;
            }else{
                end--;
            }
        }

        String ans = String.valueOf(arr);

        return ans;
        
    }
}