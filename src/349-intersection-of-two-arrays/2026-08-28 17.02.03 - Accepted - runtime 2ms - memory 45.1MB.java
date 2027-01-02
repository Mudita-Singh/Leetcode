import java.util.*;

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

        Set<Integer> set = new HashSet<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for(int num : nums1){
            set.add(num);
        }

        for(int i=0 ; i<nums2.length ; i++){
            int n = nums2[i];

            if(set.contains(n)){
                ans.add(n);

                set.remove(Integer.valueOf(n));
            }

        }
        int[] result = new int[ans.size()];
        int k=0;

        for(int n : ans){
            result[k] = n;
            k++;

        }

        return result;
        
    }
}