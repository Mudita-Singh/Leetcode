import java.util.*;

class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {

        Arrays.sort(arr2);

        int count = 0;

        for(int x : arr1) {

            int idx = lowerBound(arr2, x-d);

            if(idx == arr2.length || arr2[idx] > x+d) {
                count++;
            }
        }

        return count;
    }

    public int lowerBound(int[] arr, int target) {

        int low = 0, high = arr.length;

        while(low < high) {

            int mid = low + (high-low)/2;

            if(arr[mid] < target)
                low = mid+1;
            else
                high = mid;
        }

        return low;
    }
}