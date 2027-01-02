import java.util.*;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

        
        Map<Integer , Integer> map = new HashMap<>();
       
        ArrayList<Integer> result = new ArrayList<>();

        for(int num : nums1){
            map.put(num , map.getOrDefault(num , 0)+1);
        }

        for(int i=0 ; i<nums2.length; i++){
            if(map.containsKey(nums2[i]) && map.get(nums2[i])>0){
                map.put(nums2[i] , map.get(nums2[i])-1);
                result.add(nums2[i]);
            }
        }

        int[] ans = new int[result.size()];

        for(int i=0 ; i<result.size() ; i++){
            ans[i] = result.get(i);
        }

        return ans;
    }
}