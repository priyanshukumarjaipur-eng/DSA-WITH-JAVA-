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
    public static void addlist(TreeNode root, ArrayList<Integer> ans, int l, int h) {
        if (root == null) {
            return;
        }
        if (root.val >= l && root.val <= h) {
            ans.add(root.val);
        }
        addlist(root.left, ans, l, h);
        addlist(root.right, ans, l, h);
    }

    public static TreeNode insert(TreeNode nroot, int val) {
        if (nroot == null) {
            return new TreeNode(val);
        }
        if (val < nroot.val) {
            nroot.left = insert(nroot.left, val);
        } else {
            nroot.right = insert(nroot.right, val);
        }
        return nroot;
    }

    public TreeNode trimBST(TreeNode root, int low, int high) {
        ArrayList<Integer> ans = new ArrayList<>();
        addlist(root, ans, low, high);
        
        int n = ans.size();
        if (n == 0) return null;
        
        TreeNode nroot = new TreeNode(ans.get(0));
        for (int i = 1; i < n; i++) {
            insert(nroot, ans.get(i));
        }
        
        return nroot;
    }
}
