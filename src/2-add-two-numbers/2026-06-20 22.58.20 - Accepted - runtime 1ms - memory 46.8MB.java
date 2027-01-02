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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        int carry = 0 , sum = 0 , value = 0;

        ListNode list1 = l1;
        ListNode list2 = l2;

        while(list1 != null || list2 != null){

            int val1 = list1 != null? list1.val : 0;
            int val2 = list2 != null? list2.val : 0;

            sum = val1 + val2 + carry;
            carry = sum/10;
            sum = sum%10;

            ListNode node = new ListNode(sum);
            tail.next = node;
            tail = node;

            if(list1 != null)list1 = list1.next;
            if(list2 != null)list2 = list2.next;
        }

        if(carry > 0){
            tail.next = new ListNode(carry);
        }

        return dummy.next;
        
    }
}