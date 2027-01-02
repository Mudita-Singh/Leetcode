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
    public ListNode reverseBetween(ListNode head, int left, int right) {

        if( head == null || head.next == null || left == right)return head;

        ListNode curr = head;
        ListNode prev = null;
        ListNode next = null;

        for(int i = 1 ; i < left ; i++){
            prev = curr;
            curr = curr.next;
        }

        ListNode leftNode = prev;
        ListNode rightNode = curr;
        prev = null;

        for(int i = 0 ; i <= right-left ; i++){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        if(leftNode != null){
            leftNode.next = prev;
        }else{
            head = prev;
        }

        rightNode.next = next;

        return head;
 
    }
}