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
    public TreeNode createBinaryTree(int[][] descriptions) {


        HashMap<Integer ,TreeNode> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();

        for(int[] arr : descriptions){
            int parent = arr[0];
            int child = arr[1];

            map.putIfAbsent(parent ,new TreeNode(parent));
            map.putIfAbsent(child ,new TreeNode(child));

            TreeNode p = map.get(parent);
            TreeNode c = map.get(child);


            if(arr[2] == 1){
                p.left = c;
            }else{
                p.right = c;
            }

            set.add(child);
        }

        for(Map.Entry<Integer , TreeNode> m : map.entrySet()){
            if(!set.contains(m.getKey())){
                return m.getValue();
            }
        }

        return new TreeNode();
    }
}