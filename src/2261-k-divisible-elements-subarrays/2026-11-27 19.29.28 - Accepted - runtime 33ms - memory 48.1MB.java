import java.util.*;

class Solution {

    long base = 201L;
    long mod = 1_000_000_007L;

    public int countDistinct(int[] nums, int k, int p) {

        // HashSet<ArrayList<Integer>> set = new HashSet<>();

        // for(int i=0 ; i<nums.length ; i++){
        //     for(int j=i ; j<nums.length; j++){

        //         ArrayList<Integer> list = new ArrayList<>();
        //         int count=0;

        //         for(int m= i ; m<=j ; m++){
        //             list.add(nums[m]);
        //             if(nums[m]%p == 0)count++;
        //         }

        //         if(count<=k)set.add(list);

        //     }
        // }

        // return set.size();   

        HashSet<Long> set = new HashSet<>();

        for(int i=0 ; i<nums.length ; i++){
            long hash = 1;
            int count = 0;

            for(int j=i ; j<nums.length ; j++){

                hash = (hash*base + nums[j]);
                if(nums[j] % p == 0)count++;
                if(count <= k)set.add(hash);


            }
        } 

        return set.size();   
    }
}