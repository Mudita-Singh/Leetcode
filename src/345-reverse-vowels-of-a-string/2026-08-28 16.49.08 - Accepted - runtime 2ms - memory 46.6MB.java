import java.util.*;

class Solution {
    public String reverseVowels(String s) {

        char[] arr = s.toCharArray();
        int left =0 , right=s.length()-1;

        while(left < right){
            char ch1 = arr[left];
            char ch2 = arr[right];

            if(!isVowel(ch1) && !isVowel(ch2)){
                left++;
                right--;
                continue;

            }else if(!isVowel(ch1) && isVowel(ch2)){
                left++;
                continue;
            }else if(isVowel(ch1) && !isVowel(ch2)){
                right--;
                continue;
            }else{
                char temp = arr[left];
                arr[left]= arr[right];
                arr[right]=temp;
                left++;
                right--;
            }
        }

        String ans = new String(arr);
        return ans;
    }

    boolean isVowel(char ch){
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'O' || ch == 'U' || ch == 'I'){
                return true;
            }else{
                return false;
            }
        }
}