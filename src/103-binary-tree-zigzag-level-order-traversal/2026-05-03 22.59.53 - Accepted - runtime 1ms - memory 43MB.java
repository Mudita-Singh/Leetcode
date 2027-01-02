import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> list = new ArrayList<>();

        if(root == null) return list;

        Deque<TreeNode> dq = new ArrayDeque<>();

        dq.add(root);

        boolean reverse = false;

        while(!dq.isEmpty()){
            int size = dq.size();

            ArrayList<Integer> level = new ArrayList<>();

            for(int i = 0 ; i < size ; i++){

                TreeNode node;

                if(reverse){

                    node = dq.pollLast();
                    level.add(node.val);

                    //if(node.left != null) dq.addFirst(node.left);
                    if(node.right != null) dq.addFirst(node.right);
                    if(node.left != null) dq.addFirst(node.left);

                }else{
                    node = dq.pollFirst();
                    level.add(node.val);

                    if(node.left != null) dq.addLast(node.left);
                    if(node.right != null) dq.addLast(node.right);
                }

              

            }

            list.add(level);
            if(reverse) reverse = false;
            else reverse = true;
        }

        return list;
        
    }
}