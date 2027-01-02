import java.util.*;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();

        List<Integer> temp = new ArrayList<>();

        generate(nums , 0 , ans , temp);

        return ans;
        
    }

    public void generate(int[] nums , int index , List<List<Integer>> ans , List<Integer> temp ){

        if( index == nums.length){
            ans.add(new ArrayList<>(temp));
            return ;
        }

        temp.add(nums[index]);

        generate(nums , index+1 , ans , temp);

        temp.remove(temp.size()-1);

        generate(nums , index+1 , ans , temp);


    }
}