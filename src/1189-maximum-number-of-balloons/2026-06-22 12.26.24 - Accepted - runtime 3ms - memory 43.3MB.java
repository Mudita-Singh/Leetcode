import java.util.*;

class Solution {
    public int maxNumberOfBalloons(String text) {

        int[] arr = new int[5];
        String s = "balloon";
    
        for(char ch : text.toCharArray()){

            if(ch == 'b' )arr[0]++;
            if(ch == 'a')arr[1]++;
            if(ch == 'l')arr[2]++;
            if(ch == 'o')arr[3]++;
            if(ch == 'n')arr[4]++;
        }

        return Math.min(Math.min(arr[0] ,arr[1]) 
        , Math.min(Math.min(arr[2]/2 , arr[3]/2) , arr[4]));
    
    }
}