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
    public int pairSum(ListNode head) {

       ListNode slow = head , fast = head;

       while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
       }
        
        ListNode prev = null;
        ListNode curr = slow;

        while(curr != null){
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }

        ListNode first = head;
        ListNode second = prev;

        int max = Integer.MIN_VALUE;

        while(second != null){
            int sum = first.val + second.val;
            max = Math.max(max ,sum);
            first = first.next;
            second = second.next;
        }

        return max;
    }
}