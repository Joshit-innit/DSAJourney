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
    List<Integer> list = new ArrayList<>();
    int maxCount = 0;
    int count = 0;
    int prev = Integer.MIN_VALUE;
    public void inorder (TreeNode root) {
        if (root == null) {
            return;
        }
        inorder (root.left);
        if (count == 0 || root.val != prev) {
            count = 1;
        }
        else {
            count++;
        }

        if (count > maxCount) {
            list.clear();
            list.add(root.val);
            maxCount = count;
        }
        else if (count == maxCount){
            list.add(root.val);
        }

        prev = root.val;
        inorder(root.right);
    }
    public int[] findMode(TreeNode root) {
        inorder(root);
        return list.stream().mapToInt(val -> val).toArray();
        
    }
}