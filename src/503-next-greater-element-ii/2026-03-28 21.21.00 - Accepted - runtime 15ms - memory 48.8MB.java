import java.util.*;

class Solution {
    public int[] nextGreaterElements(int[] nums) {

        int n = nums.length;

        int[] result = new int[n];

        Stack<Integer> stack = new Stack<>();

        for(int i = (2*n) - 1 ; i >= 0 ; i--){

            int num = nums[i%n];

            while( !stack.isEmpty() && stack.peek() <= num){
                stack.pop();
            }

            if(i < n){
                if(!stack.isEmpty()){
                    result[i] = stack.peek();
                }else{
                    result[i] = -1;
                }
            }

            stack.push(num);
        }

        return result;
        
    }
}