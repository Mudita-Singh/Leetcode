import java.util.*;

class Solution {
    public int[] separateDigits(int[] nums) {

        int i = 0;

        ArrayList<Integer> list = new ArrayList<>();

        while(i < nums.length){

            String s = String.valueOf(nums[i]);
            int j = 0;

            while(j < s.length()){
                list.add(s.charAt(j) - '0');
                j++;
            }

            i++; 
        }

        int n = list.size();

        int[] ans = new int[n];

        for(int j = 0 ; j < n ; j++){
            ans[j] = list.get(j);
        }

        return ans;
    }
}