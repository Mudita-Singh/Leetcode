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
    public int getDecimalValue(ListNode head) {

        if(head == null) return 0;
        ListNode node = head;

        StringBuilder sb = new StringBuilder();

        while(node != null){

            sb.append(node.val);
            node = node.next;
        }

        String s = sb.toString();

        int ans = Integer.parseInt(s , 2);

        return ans;
        
    }
}