import java.util.*;

class Solution {
    public boolean backspaceCompare(String s, String t) {

        Stack<Character> st = new Stack<>();

        for(int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);
            if(!st.isEmpty() && ch == '#'){
                st.pop();
                continue;
            }
            if(ch != '#')st.push(ch);
        }

        StringBuilder sb1 = new StringBuilder();

        while(!st.isEmpty()){
            sb1.append(st.pop());
        }
        
        for(int i=0 ; i<t.length() ; i++){
            char ch = t.charAt(i);
            if(!st.isEmpty() && ch == '#'){
                st.pop();
                continue;
            }
            if(ch != '#')st.push(ch);
        }

        StringBuilder sb2 = new StringBuilder();

        while(!st.isEmpty()){
            sb2.append(st.pop());
        }

        return sb1.toString().equals(sb2.toString());
    }
}