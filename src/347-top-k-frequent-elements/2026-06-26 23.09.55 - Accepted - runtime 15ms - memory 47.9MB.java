import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer , Integer> map = new HashMap<>(); // O(m)

        for(int i=0 ; i< nums.length ;i++){
         map.put(nums[i] , map.getOrDefault(nums[i] ,0)+1);
        } //O(n)

        PriorityQueue<Integer> pq = new PriorityQueue<>((a ,b) -> map.get(a) - map.get(b)); //O(k)

        for(Map.Entry<Integer ,Integer> m : map.entrySet()){ 
            pq.add(m.getKey());
            if(pq.size() > k){
                pq.poll();
            }
        } //O(m logk)

        int[] arr = new int[k]; //O(k)

        for(int i=0 ; i<k ;i++){
            arr[i] = pq.poll();
        }//O(k log k)

        return arr;  // O(n+ mlogk+ klogk)  // O(m+k+k) ~ O(m)

    }
}