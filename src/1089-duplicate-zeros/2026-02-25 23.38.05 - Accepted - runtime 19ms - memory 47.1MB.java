import java.util.*;

class Solution {
    public void duplicateZeros(int[] arr) {

        int i = 0;
        int j = arr.length-1;

        while(i<arr.length){
            if(arr[i] == 0){
                while(j != i){
                    arr[j] = arr[j-1];
                    j--;
                }
                j = arr.length - 1;
                i = i+2;
            }
            else{
                i++;
            }
        }
        
    }
}