package treeCate;
import java.util.*;

/**
 * 102.二叉树的层序遍历
 * 给你一个二叉树，请你返回其按层序遍历得到的节点值。
 * （即逐层地，从左到右访问所有节点）。
 *
 * 英文：
 * Given a binary tree, return its level order traversal.
 * (i.e., from left to right, level by level).
 *
 * 思路：
 * 使用队列来实现层序遍历，先将根节点入队，然后逐层处理每个节点，将其子节点入队。
 */


public class LevelOrder {
    public List<List<Integer>> levelOrder(TreeNode root) {
        if(root==null)return new ArrayList<>();
        Queue<TreeNode> queue =new LinkedList<>();
        List<List<Integer>> res = new ArrayList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size(); // 当前层的节点数
            List<Integer> level  = new ArrayList<>();
            TreeNode node;
            for (int i = 0; i < size; i++) { // 遍历当前层的所有节点
                node = queue.poll();
                level.add(node.val); // 将当前节点的值添加到当前层的列表中
                if(node.left!=null)queue.offer(node.left);
                if(node.right!=null) queue.offer(node.right);
            }
            res.add(level);

        }

        return res;

    }
}
