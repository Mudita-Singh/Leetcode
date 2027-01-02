import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        generate(candidates , target , ans , temp , 0);

        return ans;
        
    }

    public void generate(int[] candidates , int target , List<List<Integer>> ans , List<Integer> temp , int index){

        if(target == 0){
            ans.add(new ArrayList<>(temp));
            return;
        }

        if(index > candidates.length-1 || target < 0){
            return;
        }

        temp.add(candidates[index]);

        generate(candidates , target - candidates[index] , ans ,temp , index);

        temp.remove(temp.size() -1);

        generate(candidates , target , ans ,temp , index+1);


       
    }
}