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

    // extra space - O(n)

    // Queue<TreeNode> queue = new LinkedList<>();

    public void flatten(TreeNode root){

       /* insert(root);

        TreeNode node = queue.poll();

        while(!queue.isEmpty()){
            TreeNode curr = queue.poll();
            node.left = null;
            node.right = curr;

            node = curr;
        }

        
    }

    public void insert( TreeNode node){

        if(node == null)return;

        queue.add(node);
        insert(node.left);
        insert(node.right);  */


        // O(1) space

        if(root == null) return;

        TreeNode curr = root;

        while(curr != null){

            if(curr.left != null){

                TreeNode temp = curr.left;

                while(temp.right != null){
                    temp = temp.right;
                }

                temp.right = curr.right;
                curr.right = curr.left;
                curr.left = null;
            }

            curr = curr.right;
        }
    }
}