import java.util.*;

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

       /* int i = 0;
        int k = m+n;

        while(m < k){
            nums1[m] = nums2[i];
            i++;
            m++;
        }

        Arrays.sort(nums1);   // O( klogk )  */


        int i =  m-1;
        int j = n-1;
        int s = m+n-1;
    

        while( i >= 0 && j >= 0){

            if(nums1[i] > nums2[j]){
                nums1[s] = nums1[i] ;
                i--;

            }else{

                nums1[s] = nums2[j];
                j--;

            }

            s--;
        }


        while(i >= 0){
            nums1[s] = nums1[i];
            i--;
            s--;
        }

        while(j >= 0){
            nums1[s] = nums2[j];
            j--;
            s--;
        }
    }
}