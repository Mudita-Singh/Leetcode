import java.util.*;

class Solution {
    public int maxDepth(String s) {
        //Stack<Character> st = new Stack<>();
        int count =0;
        int depth =0;

        for(int i=0; i <s.length() ;i++){
            char ch = s.charAt(i);

            if(ch == '(' ){
                depth++;
                count = Math.max(count , depth);
            }else if(ch == ')'){
                depth--;
            }
        }

        return count;
        
    }
}