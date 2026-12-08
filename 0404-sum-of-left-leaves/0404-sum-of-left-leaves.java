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
    int sum=0;
    void count(TreeNode node){
        if(node!=null){
            if(node.left!=null){
                if(node.left.left==null && node.left.right==null){
                    sum+=node.left.val;
                }
            }
            count(node.left);
            count(node.right);
        }
    }
    public int sumOfLeftLeaves(TreeNode root) {
        count(root);
        return sum;
    }
}