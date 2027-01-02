import java.util.*;

class Solution {
    public int getLucky(String s, int k) {

        StringBuilder sb = new StringBuilder();
        int i =0;

        while(i < s.length()){
            char ch = s.charAt(i);
            sb.append(ch-'a' +1);
            i++;
        }
        int num=0;
        while(k != 0){
            num =0;
            for(int j=0 ; j < sb.length() ; j++){
                
            int a = sb.charAt(j) -'0';
            num = num+ a;
                
            
            }
            sb = new StringBuilder(String.valueOf(num));
            k--;
        }


        return num;  
    }
}