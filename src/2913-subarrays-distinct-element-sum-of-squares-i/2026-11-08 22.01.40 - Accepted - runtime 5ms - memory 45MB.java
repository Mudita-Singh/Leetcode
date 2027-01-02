import java.util.*;

class Solution {
    public int sumCounts(List<Integer> nums) {

        int sum =0;
        // for(int i=0 ; i<nums.size(); i++){
        //      //Set<Integer> set = new HashSet<>();
        //     for(int j=i ; j<nums.size() ; j++){
        //         Set<Integer> set = new HashSet<>();
        //         for(int k=i ; k<=j ;k++){
        //             set.add(nums.get(k));
        //         }

        //         sum += set.size()*set.size();
    
        //     }
        // }


        for(int i=0 ; i<nums.size() ;i++){
            boolean[] visit = new boolean[101];
            int count=0;

            for(int j=i ; j<nums.size() ;j++){
                if(!visit[nums.get(j)]){
                    visit[nums.get(j)] = true;
                    count++;
                }

                sum += count*count;
            }

        }


        return sum;
        
    }
}