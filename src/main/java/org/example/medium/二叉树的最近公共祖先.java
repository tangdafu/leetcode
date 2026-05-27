package org.example.medium;

public class 二叉树的最近公共祖先 {

    TreeNode res = null;

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        dfs(root,p,q);
        return res;
    }

    public boolean dfs(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) return false;
        boolean l = dfs(root.left,p,q);
        boolean r = dfs(root.right,p,q);

        if ((l && r) || (( root == p || root == q ) && ( l || r ))) {
            res = root;
        }

        return l || r || root == p || root == q;

    }
}
