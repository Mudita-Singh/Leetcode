import java.util.*;

class Solution {
    public boolean checkIfPangram(String sentence) {

        boolean[] arr = new boolean[26];

        for( char ch : sentence.toCharArray()){
            arr[ch -'a'] = true;
        }

        for( int j = 0 ; j< 26 ; j++){

            if(!arr[j]){
                return false;
            }
        }

        return true;
    }
}