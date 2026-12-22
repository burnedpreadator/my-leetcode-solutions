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
    public List<Integer> res = new ArrayList<>();
    public List<Integer> rightSideView(TreeNode root) {
        rightview(root, 0);
        return res;
    }

    public void rightview(TreeNode node, int depth) {
        if(node == null){
            return;
        }
        if(depth == res.size()){
            res.add(node.val);
        }
        rightview(node.right, depth+1);
        rightview(node.left, depth+1);
    }
}