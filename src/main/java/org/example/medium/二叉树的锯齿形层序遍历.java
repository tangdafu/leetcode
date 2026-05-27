package org.example.medium;

import java.util.*;

public class 二叉树的锯齿形层序遍历 {


    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {


        List<List<Integer>> res = new LinkedList<>();

        if (root == null) return res;

        Queue<TreeNode> q = new ArrayDeque<>();

        q.add(root);

        boolean direction = true;

        while (!q.isEmpty()) {
            Deque<Integer> levelList = new LinkedList<Integer>();
            int size = q.size();
            while (size > 0) {
                size--;
                TreeNode node = q.poll();
                if (node.left != null ) {
                    q.add(node.left);
                }
                if (node.right != null ) {
                    q.add(node.right);
                }
                if (direction) {
                    levelList.offerLast(node.val);
                } else {
                    levelList.offerFirst(node.val);
                }
            }
            res.add(new LinkedList<>(levelList));
            direction = !direction;
        }

        return res;
    }
}
