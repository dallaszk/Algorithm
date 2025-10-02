package treeCate;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * 199. 二叉树的右视图
 * 给定一个二叉树的根节点 root ，想象自己站在它的右侧，返回从顶部到底部的第一个节点的值。
 *
 * 英文：
 * Given the root of a binary tree, imagine yourself standing on the right side of it, return the values of the nodes you can see ordered from top to bottom.
 *
 * 思路：
 * 1. 使用广度优先搜索（BFS）遍历二叉树。
 * 2. 在每一层中，记录最右侧的节点值。
 * 3. 将每一层的最右侧节点值添加到结果列表中。
 *
 * 时间复杂度：O(N)，其中 N 是二叉树的节点数，因为需要遍历所有节点。
 * 空间复杂度：O(W)，其中 W 是二叉树的最大宽度，最坏情况下为 O(N)。
 */

public class RightSideView {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null)
            return result;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            TreeNode node;
            for (int i = 0; i < size; i++) {
                node = queue.poll();
                if (i == 0)
                    result.add(node.val);
                if (node.right != null)
                    queue.offer(node.right);
                if (node.left != null)
                    queue.offer(node.left);

            }
        }

        return result;

    }
}
