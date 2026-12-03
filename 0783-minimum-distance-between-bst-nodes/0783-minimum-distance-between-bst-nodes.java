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
    public int minValue = Integer.MAX_VALUE;
    TreeNode prev = null;
    public int minDiffInBST(TreeNode root) {
        if (root == null) {
            return minValue;
        }
        minDiffInBST(root.left);

        if (prev != null) {
            minValue = Math.min(minValue, Math.abs(root.val - prev.val));
        }

        prev = root;

        minDiffInBST(root.right);
        
        return minValue;
    }
}