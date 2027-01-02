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
    public int minDepth(TreeNode root) {

        return depth(root);
        
    }

    public int depth(TreeNode root){
        if(root == null)return 0;

        int left = depth(root.left);
        int right = depth(root.right);
        int min;

        if(left == 0){
            min = right + 1;
        }else if(right == 0){
            min = left + 1;
        }else{

            min = Math.min(left , right) + 1;

        }

        return min;
    }
}