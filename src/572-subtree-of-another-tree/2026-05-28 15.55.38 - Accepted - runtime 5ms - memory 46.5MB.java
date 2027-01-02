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

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        // main tree finished
        if(root == null) return false;

        // check if subtree starts here
        if(isSame(root, subRoot)) return true;

        // otherwise search left or right
        return isSubtree(root.left, subRoot) ||
               isSubtree(root.right, subRoot);
    }

    public boolean isSame(TreeNode root, TreeNode subRoot){

        // both null
        if(root == null && subRoot == null) return true;

        // one null
        if(root == null || subRoot == null) return false;

        // values different
        if(root.val != subRoot.val) return false;

        // check left and right
        return isSame(root.left, subRoot.left) &&
               isSame(root.right, subRoot.right);
    }
}