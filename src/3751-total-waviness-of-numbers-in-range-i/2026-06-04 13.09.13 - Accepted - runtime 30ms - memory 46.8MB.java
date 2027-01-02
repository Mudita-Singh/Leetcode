import java.util.*;

class Solution {
    public int totalWaviness(int num1, int num2) {

        int waviness = 0;

        while(num1 <= num2){

            String s = String.valueOf(num1);

            for(int i =1 ; i < s.length() -1; i++){

                if(s.length() < 3) continue;

                if(s.charAt(i-1) < s.charAt(i) && s.charAt(i+1) < s.charAt(i)){
                    waviness++;
                }
                if(s.charAt(i-1) > s.charAt(i) && s.charAt(i+1) > s.charAt(i)){
                    waviness++;
                }
            }

            num1++;
        }


        return waviness++;
        
    }
}