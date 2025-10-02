package treeCate;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 给定一个二叉树的 根节点 root，请找出该二叉树的 最底层 最左边 节点的值。
 *
 * 假设二叉树中至少有一个节点。
 */

public class FindBottomLeftValue {
    public int findBottomLeftValue(TreeNode root) {
        if (root.left == null && root.right == null) {
            return root.val;
        }


        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int result = root.val;


        while (!queue.isEmpty()) {
            int size = queue.size(); // 当前层的节点数


            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if(i==0){
                    result = node.val;
                }
                if (node.left != null) {
                    queue.offer(node.left);

                }
                if (node.right != null) {
                    queue.offer(node.right);

                }
            }
        }

        return result;
    }
}
