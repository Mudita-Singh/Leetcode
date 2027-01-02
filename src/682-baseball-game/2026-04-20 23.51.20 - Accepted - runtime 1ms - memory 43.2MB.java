import java.util.*;

class Solution {
    public int calPoints(String[] operations) {

        int[] ans = new int[operations.length];
        int sum = 0 , k = 0;

        for(int i = 0; i < operations.length ; i++){
            if(operations[i].equals("C")){
                k--;
            }else if(operations[i].equals("D")){
                ans[k] = 2*ans[k-1];
                k++;

                }else if(operations[i].equals("+")){
                    ans[k] = ans[k-1] + ans[k-2];
                    k++;
                }else{
                    int num = Integer.parseInt(operations[i]);
                    ans[k] = num;
                    k++;
                }
        }

        for(int j = 0 ; j < k ; j++){
            sum += ans[j];
        }

        return sum;
        
    }
}