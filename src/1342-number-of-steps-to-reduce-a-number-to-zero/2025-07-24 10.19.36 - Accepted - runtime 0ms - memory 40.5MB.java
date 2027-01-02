import java.util.*;

/*class Solution {
    public int numberOfSteps(int num) {

        int count = 0;

    while(num != 0){
        if(num%2 == 0){
            num = num/2;
            count ++ ;
        }
        else{
            num = num - 1;
            count ++ ;
        }
    }
        
        return count;

    }
} */

class Solution{
    public int numberOfSteps(int num){
        return recursionHelper(num , 0);
    }

    public int recursionHelper(int num , int steps){
        if(num == 0){
            return steps;
        }
        else if(num % 2 == 0){
            return recursionHelper(num/2 , ++steps);
        }
        else{
            return recursionHelper(num-1 , ++steps);
        }
    }
}