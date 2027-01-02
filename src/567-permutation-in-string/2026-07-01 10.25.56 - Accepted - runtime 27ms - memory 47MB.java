import java.util.*;

class Solution {
    public boolean checkInclusion(String s1, String s2) {

        HashMap<Character ,Integer> m1 = new HashMap<>();
        HashMap<Character ,Integer> m2 = new HashMap<>();

        for(int i=0 ; i<s1.length() ;i++){
            char ch = s1.charAt(i);
            m1.put(ch , m1.getOrDefault(ch ,0)+1);
        }

        int size = s1.length();
        int left =0;
        int k=0;

        for(int i=0 ; i<s2.length() ;i++){
            char ch = s2.charAt(i);
            m2.put(ch , m2.getOrDefault(ch , 0)+1);
            k++;

            while(k > size){
                m2.put(s2.charAt(left) , m2.get(s2.charAt(left))-1);
                if(m2.get(s2.charAt(left)) == 0) m2.remove(s2.charAt(left));
                k--;
                left++;
            
            }

            if(k==size){
                if(m1.equals(m2))return true;
            }
        }

        return false;
    }

}