import java.util.*;

/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {

        /*
        if(root == null) return null;   // extra space - O(n) because of queue  tim- o(n)

        Queue<Node> queue = new LinkedList<>();

        queue.add(root);

        while(!queue.isEmpty()){

            int size = queue.size();

            for(int i = 0 ; i < size ; i++){

                Node node = queue.poll();

                if(i == size-1) {
                    node.next = null;
                }else{
                    node.next = queue.peek();
                }

                if(node.left != null) queue.add(node.left);
                if(node.right != null) queue.add(node.right);

            }
        }
        return root;*/


        // w/o extra space in O(1) and time O(n)

        if(root == null)return null;

        Node node = root;

        while(node.left != null){

            Node curr = node;
            while(curr != null){
                curr.left.next = curr.right;

                if(curr.next != null){
                    curr.right.next = curr.next.left;
                }

                curr = curr.next;
            }

            node = node.left;
        }

        return root;

    }
}