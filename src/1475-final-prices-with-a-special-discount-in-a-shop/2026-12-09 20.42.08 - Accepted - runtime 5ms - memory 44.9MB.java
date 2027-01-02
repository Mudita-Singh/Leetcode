import java.util.*;

class Solution {
    public int[] finalPrices(int[] prices) {
        int[] ans = new int[prices.length];

        Stack<Integer> st = new Stack<>();

        for(int i=prices.length-1 ; i>=0 ; i--){
            while(!st.isEmpty() && st.peek()>prices[i]){
                st.pop();
            }

            if(!st.isEmpty()){
                ans[i] = st.peek();
            }else{
                ans[i] = 0;
            }
            st.push(prices[i]);
        }

        for(int i=0 ; i<ans.length ; i++){
            ans[i] = prices[i] - ans[i]; 
        }

        return ans;
        
    }
}