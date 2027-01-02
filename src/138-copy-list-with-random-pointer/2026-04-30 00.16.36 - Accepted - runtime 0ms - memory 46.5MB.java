import java.util.*;

/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {

        if(head == null)return null;

        HashMap<Node , Node> map = new HashMap<>();

        Node Nodehead = null;
        Node dummy = head;
        int value = 0;  Node tail = null;

        while(dummy != null){

            value = dummy.val;

            Node node = new Node(value);

            if(tail == null){
                tail = node;
                Nodehead = node;
            }else{
                tail.next = node;
                tail = node;
            }

            map.put(dummy , node);

            dummy = dummy.next;
        }

        dummy =  head;

        while(dummy != null){

            Node temp = map.get(dummy);

            temp.random = map.get(dummy.random);

            dummy = dummy.next;
        }

        return Nodehead;
        
    }
}