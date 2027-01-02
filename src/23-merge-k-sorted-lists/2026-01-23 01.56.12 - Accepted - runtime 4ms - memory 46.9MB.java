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
    public ListNode mergeKLists(ListNode[] lists) {

       /*if(lists.length == 0)return null;
    
        ArrayList<Integer> list = new ArrayList<>();
        ListNode curr;

        for(int i = 0 ; i < lists.length ; i++){

            curr = lists[i];

            while(curr != null){
                list.add(curr.val);
                curr = curr.next;
            }
        }

        Collections.sort(list);

        if(list.size() == 0)return null;
        ListNode head = new ListNode(list.get(0));
        curr = head;

        for(int i = 1 ; i < list.size() ; i++){
            ListNode node = new ListNode(list.get(i));
            curr.next = node;
            curr = node;
        }


        return head;  // time complexity - O(n) */

        PriorityQueue<ListNode> pq =
            new PriorityQueue<>((a, b) -> a.val - b.val);

        
        for (ListNode node : lists) {
            if (node != null) {
                pq.add(node);
            }
        }

        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        while (!pq.isEmpty()) {
            ListNode min = pq.poll();
            curr.next = min;
            curr = curr.next;

            if (min.next != null) {
                pq.add(min.next);
            }
        }

        return dummy.next;



    }
}