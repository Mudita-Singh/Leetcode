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
    public ListNode reverseKGroup(ListNode head, int k) {

        if(head == null || head.next == null || k == 1)return head;

        ListNode prev = null;
        ListNode curr = head;
        ListNode next;

        int count = k;

        // check if nodes >= k
        for(int i = 0; i < k ; i++){
            if(curr == null) return head;
            curr = curr.next;

        }

        curr = head;

        // swap nodes
        while(curr != null && count > 0){

            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

            count--;

        }

        head.next = reverseKGroup(curr , k);

        return prev ;
    }
}