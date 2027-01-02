import java.util.*;

class Solution {
    public boolean validPalindrome(String s) {

        int l = 0;
        int r = s.length()-1 ;
        char left , right;

        while(l < r){

         left = s.charAt(l);
         right = s.charAt(r);

         if( left == right){
            l++;
            r--;
            continue;
         }else{
            return isPalindrome(s , l+1 , r ) ||
            isPalindrome(s , l , r-1 );
         }

        }

       return true;
        
    }

    public boolean isPalindrome(String s , int l , int r ){

        while(l < r){
            if(s.charAt(l) == s.charAt(r)){
                l++;
                r--;
                continue;
            }else{
                return false;
            }
        }

        return true;
        
    }
}