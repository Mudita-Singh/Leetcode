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

    int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {

        longestPath(root);
        return diameter -1;
        
    }

    public int longestPath(TreeNode node ){
        if(node == null)return 0;

        int dia = 0;

        int leftTree = longestPath(node.left );
        int rightTree = longestPath(node.right );

        dia = leftTree + rightTree + 1;

        diameter = Math.max(diameter , dia);

        return Math.max(leftTree , rightTree) + 1;
    }
    
}