import java.util.*;

class Solution {
    public String reverseStr(String s, int k) {

        char[] arr = s.toCharArray();
        int len = arr.length;
        int i = 0;
        int j = 0;

        while(i < len-1){
            j = Math.min(len-1 , i+k-1);
            swap(arr , i , j);
            i = i + 2*k;
        }

        String str = String.valueOf(arr);

        return str;
        
    }

    public static void swap(char[] arr , int i , int j){
        
        while(i < j){
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;

        }
    }
}