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
    public static void addlist(TreeNode root,ArrayList<Integer> ans){
        if(root==null) return;
        ans.add(root.val);
        addlist(root.left,ans);
        addlist(root.right,ans);
    }
    public TreeNode increasingBST(TreeNode root) {
        ArrayList<Integer> ans=new ArrayList<>();
        addlist(root,ans);
        Collections.sort(ans);
        TreeNode nroot=new TreeNode(ans.get(0));
        int n=ans.size();
        TreeNode curr=nroot;
        for(int i=1;i<n;i++){
            curr.right=new TreeNode(ans.get(i));
            curr=curr.right;
        }
        return nroot;
    }
}