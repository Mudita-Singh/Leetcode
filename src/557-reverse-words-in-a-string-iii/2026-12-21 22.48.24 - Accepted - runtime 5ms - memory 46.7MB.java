import java.util.*;

class Solution {
    public String reverseWords(String s) {

        String[] arr = s.split(" ");
        StringBuilder sb = new StringBuilder();

        for(int i=0 ; i<arr.length ; i++){

            StringBuilder st = new StringBuilder(arr[i]);
            arr[i] = st.reverse().toString();
            sb.append(arr[i]);
            if(i != arr.length-1)sb.append(" ");
        }

        return sb.toString();
        
    }
}