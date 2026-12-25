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
    public int preoderIndex;
    public final Map<Integer, Integer> inorderMap = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || inorder == null || preorder.length != inorder.length) {
            return null;
        }
        
        inorderMap.clear();
        for(int i=0; i<inorder.length; i++){
            inorderMap.put(inorder[i], i);
        }
        preoderIndex = 0;
        return build(preorder, 0, inorder.length - 1);
    }

    public TreeNode build(int[] preorder, int inLeft, int inRight){
        if(inLeft > inRight){
            return null;
        }

        int rootNode = preorder[preoderIndex++];
        TreeNode root = new TreeNode(rootNode);
        int splitIndex = inorderMap.get(rootNode);

        root.left = build(preorder, inLeft, splitIndex-1);
        root.right = build(preorder, splitIndex+1, inRight);

        return root;
    }
}