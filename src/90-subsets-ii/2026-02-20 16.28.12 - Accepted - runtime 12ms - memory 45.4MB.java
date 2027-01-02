import java.util.*;

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();

        List<Integer> temp = new ArrayList<>();

        generate(ans , temp ,  0 , nums);

        return ans;
        
    }

    public void generate(List<List<Integer>> ans , List<Integer> temp , int index , int[] nums){

        if(index == nums.length){
          
            if(!ans.contains(temp)){
            
                ans.add(new ArrayList<>(temp));
            }

            return;
        }

        temp.add(nums[index]);

        generate(ans , temp , index+1 , nums);

        temp.remove(temp.size() - 1);

        generate(ans , temp , index+1 , nums);
    }
}