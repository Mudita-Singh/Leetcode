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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {

        List<List<Integer>> list = new ArrayList<>();

        if(root == null) return list;

        Queue<TreeNode> queue = new LinkedList<>();

        queue.add(root);

        while(!queue.isEmpty()){

            List<Integer> list2 = new ArrayList<>();
            int size = queue.size();

            for(int i = 0 ; i < size ; i++){

                TreeNode node = queue.poll();

                if(node.left != null)queue.add(node.left);
                if(node.right != null)queue.add(node.right);

                list2.add(node.val);
            }

            list.add(list2);

        }

        Collections.reverse(list);

        return list;
        
    }
}