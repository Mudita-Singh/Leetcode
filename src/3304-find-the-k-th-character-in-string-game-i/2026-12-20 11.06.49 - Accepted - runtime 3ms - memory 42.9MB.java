import java.util.*;

class Solution {
    public char kthCharacter(int k) {

        StringBuilder sb = new StringBuilder("a");

        return rec(sb , k);
        
    }

    char rec(StringBuilder sb , int k){
        if(sb.length() >= k){
            return sb.charAt(k-1);
        }
        int n = sb.length();

        for(int i=0 ; i<n ; i++){
            int val = sb.charAt(i)+1;
           // if(val > (int)'z') val = val-26;
            sb.append((char)val);
        }

        return rec(sb , k);
    }
}