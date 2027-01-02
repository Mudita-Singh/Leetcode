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
    public ListNode removeNthFromEnd(ListNode head, int n) {

        // if(head == null) return head;
       
        // ListNode temp = head;
        // int count = 0;

        // while(temp != null){
        //     count++;
        //     temp = temp.next;
        // }

        // if(count == n){
        //     return head.next;
        // }

        // int k = count - n;
        // temp = head;

        // for(int i = 0 ; i < k - 1 ; i++){
        //     temp = temp.next;
        // }

        // temp.next = temp.next.next;

        // return head;


        if(head == null)return head;

        ListNode dummy = new ListNode();
        dummy.next = head;

        ListNode slow = dummy;
        ListNode fast = dummy;

        for(int i = 0 ; i < n+1 ; i++){
            fast = fast.next;
        }

        while(fast != null){
            slow = slow.next;
            fast = fast.next;
        }

        slow.next = slow.next.next;

        return dummy.next;
        
    }
}