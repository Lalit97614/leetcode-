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
    public boolean helper(TreeNode root){
        if(root==null){
            return true;
        }
        boolean lth = helper(root.left);
        boolean rth = helper(root.right);
        if(lth){
            root.left=null;
        }
        if(rth){
            root.right=null;
        }
        if(root.val==0&&root.left==null&&root.right==null){
            return true;
        }
        return false ;
    }
    public TreeNode pruneTree(TreeNode root) {
       boolean ans = helper(root);
       if(ans){
        return null;
       }
       return root;
    }
}