import java.util.*;

/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int start = 0;
        int end = mountainArr.length() - 1;

        int peak = peakIndexInMountainArray(mountainArr, start, end);

        // Search in the increasing part
        int ans = searchLeft(target, mountainArr, 0, peak);
        if (ans != -1) return ans;

        // Search in the decreasing part
        return searchRight(target, mountainArr, peak + 1, mountainArr.length() - 1);
    }

    public static int peakIndexInMountainArray(MountainArray mountainArr, int start, int end) {
        while (start < end) {
            int mid = start + (end - start) / 2;
            int midVal = mountainArr.get(mid);
            int nextVal = mountainArr.get(mid + 1);
            if (midVal < nextVal) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }
        return start;
    }

    public static int searchLeft(int target, MountainArray mountainArr, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;
            int midVal = mountainArr.get(mid);
            if (midVal == target) return mid;
            if (midVal < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }

    public static int searchRight(int target, MountainArray mountainArr, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;
            int midVal = mountainArr.get(mid);
            if (midVal == target) return mid;
            if (midVal > target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }
}
