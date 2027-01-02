import java.util.*;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public void reorderList(ListNode head) {

        if(head == null || head.next == null) return;

        ListNode slow = head , fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode curr = slow.next , temp = null;
        slow.next = null;
        ListNode prev =  null;

        while(curr != null){
            temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;

        }

        ListNode l1 = head , l2 = prev ;
        int n = 0; 

        while( l1 != null && l2 != null){
            if( n % 2 == 0){
                temp = l1.next;
                l1.next = l2;
                l1 = temp;

            }else{
                temp = l2.next;
                l2.next = l1;
                l2 = temp;
            }
            n++;

        }

       }

    
}