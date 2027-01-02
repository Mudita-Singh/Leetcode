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

    int idx = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        int start = 0;
        int end = inorder.length -1;

        return build(preorder , inorder , start , end) ;
        
    }

    TreeNode build(int[] preorder , int[] inorder , int start , int end ){

        if(start > end) return null;

        TreeNode root = new TreeNode(preorder[idx]);
        idx++;

        int mid = 0;

        for(int i = start ; i <= end ; i++){
            if(inorder[i] == root.val){
                mid = i;
                break;
            }
        }

        root.left = build(preorder , inorder , start , mid - 1);
        root.right = build(preorder , inorder , mid + 1 ,end );

        return root;
        
    }
}