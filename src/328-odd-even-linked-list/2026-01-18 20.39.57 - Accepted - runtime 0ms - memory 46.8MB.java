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
    public ListNode oddEvenList(ListNode head) {

        // extra space O(n) -> for n nodes 

        /*if(head == null || head.next == null)return head;

        ListNode curr = new ListNode(head.val);
        ListNode temp = head.next;
        ListNode node = curr;

        int i = 2;

        while(temp != null){
            if(i%2 != 0){
                curr.next = new ListNode(temp.val);
                curr = curr.next;
            }

            i++;
            temp = temp.next;
        }

        temp = head.next;
        i = 2;

        while(temp != null){
            if(i%2 == 0){
                curr.next = new ListNode(temp.val);
                curr = curr.next;
            }

            i++;
            temp = temp.next;
        }

        curr.next = null;
        return node; */


        // w/o extra space

        if(head == null || head.next == null)return head;

        ListNode odd = head;
        ListNode even = head.next;
        ListNode newHead = even;

        while(even != null && even.next != null){
            odd.next = even.next;
            odd = odd.next;

            even.next = odd.next;
            even = even.next;
        }

        odd.next = newHead;

        return head; 
     
    }
}