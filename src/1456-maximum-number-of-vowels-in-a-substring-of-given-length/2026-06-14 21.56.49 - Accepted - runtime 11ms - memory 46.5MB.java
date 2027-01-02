import java.util.*;

class Solution {
    public int maxVowels(String s, int k) {

        //int max = Integer.MIN_VALUE;

        // for(int i=0 ; i<=s.length()-k ;i++){
        //     String str = s.substring(i , i+k);
        //     int count=0;

        //     for(char ch : str.toCharArray()){
        //         if(ch == 'a' || ch=='e' || ch == 'i' || ch=='o' || ch=='u'){
        //             count++;
        //         }
        //     }

        //     max = Math.max(max ,count);

        // }

        int count=0;

        for(int i=0 ; i<k ;i++){
            if(vowel(s.charAt(i))){
                count++;
            }
        }

        int max = count;

        for(int i=k ; i< s.length() ;i++){
            if(vowel(s.charAt(i))){
                count++;
            }

            if(vowel(s.charAt(i-k))){
                count--;
            }

            max = Math.max(max ,count);
        }

        return max;
        
    }

    boolean vowel(char ch){
        if(ch == 'a' || ch =='e' || ch=='i' || ch=='o' || ch=='u'){
            return true;
        }else{
            return false;
        }
    }
}