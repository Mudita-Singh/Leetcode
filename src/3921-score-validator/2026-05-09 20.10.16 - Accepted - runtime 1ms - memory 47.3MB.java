import java.util.*;

class Solution {
    public int[] scoreValidator(String[] events) {

        int score = 0;
        int counter = 0;
        int i = 0;

        while(i < events.length && counter < 10){
            String s = events[i];

            if(s.equals("W")){
                counter++;
            }else if(s.equals("WD") || s.equals("NB")){
                score++;
            }else{
                int num = s.charAt(0) - '0';
                score = score + num;
            }
            i++;
        }

        return new int[]{score , counter};
        
    }
}