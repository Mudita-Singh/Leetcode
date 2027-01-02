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
    public boolean isCousins(TreeNode root, int x, int y) {

        Queue<TreeNode> queue = new LinkedList<>();

        queue.add(root);

        while(!queue.isEmpty()){

            int size = queue.size();

            boolean isX = false;
            boolean isY = false;


            for(int i = 0 ; i < size ; i++){

                TreeNode node = queue.poll();

                if(node.val == x) isX = true;
                if(node.val == y) isY = true;

                //sibling

                if(node.left != null && node.right != null){

                    if(node.left.val == x && node.right.val == y) return false;
                    if(node.left.val == y && node.right.val == x) return false;
                    
                }
            

                if(node.left != null) queue.add(node.left);
                if(node.right != null) queue.add(node.right);
            }

            if(isX && isY) return true;
        }

        return false;
        
    }
}