import java.util.*;

class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int min = 0;
        int max =0;

        for(int i =0 ; i <weights.length ;i++){
            max += weights[i];

            if(weights[i]> min){
                min = weights[i];
            }
        }

        int start = min;
        int end = max;
       

        while(start < end){
            int capacity = start +(end-start)/2;
            int sum = 0, d = 1 , i = 0;

            while(i < weights.length){
                if(weights[i]+sum <= capacity){
                    sum += weights[i];
                }else{
                    d++;
                    sum = weights[i];
                }
                i++;
            }

            if(d <= days){
                end = capacity;
            }else{
                start = capacity+1;
            }

        }

        return start;      
        
    }
}