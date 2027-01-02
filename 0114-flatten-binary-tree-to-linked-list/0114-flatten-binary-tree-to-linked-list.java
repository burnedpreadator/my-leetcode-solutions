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
    private TreeNode tail;

    public void flatten(TreeNode root) {
        if (root == null) {
            return;
        }
        TreeNode dummy = new TreeNode(0);
        tail = dummy;
        dfs(root);
    }

    public void dfs(TreeNode curr){
        if(curr == null){
            return;
        }
        TreeNode left = curr.left;
        TreeNode right = curr.right;

        tail.right = curr;
        tail.left = null;
        tail = curr;

        dfs(left);
        dfs(right);
    }
}