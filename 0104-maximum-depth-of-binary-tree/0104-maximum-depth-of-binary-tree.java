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
    public int m(TreeNode root,Integer i){
        if (root==null){return i;}
        return Math.max(m(root.left,i+1),m(root.right,i+1));
    }
    public int maxDepth(TreeNode root) {
        return m(root,0);
    }
}