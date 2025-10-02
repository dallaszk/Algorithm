package treeCate;

/**
 * * 104. 二叉树的最大深度
 * 给定一个二叉树，找出其最大深度。
 * 二叉树的深度为根节点到最远叶子节点的最长路径上的节点数。
 * 如果根节点为空，则深度为 0。
 * * 示例：
 * 输入：root = [3,9,20,null,null,15,7]
 * 输出：3
 * * 英文：
 * Given a binary tree, find its maximum depth.
 * The maximum depth is the number of nodes along the longest path from the root node down to the farthest leaf node.
 * If the root is null, the depth is 0.
 *
 * 思路：
 * 使用递归遍历二叉树，计算每个节点的深度。对于每个节点，深度等于其左子树和右子树深度的最大值加一。
 * 时间复杂度为 O(n)，其中 n 是二叉树的节点数，因为每个节点都被访问一次。
 * 空间复杂度为 O(h)，其中 h 是二叉树的高度，递归调用栈的深度。
 */

public class MaxDepth {
    public int maxDepth(TreeNode root) {
        return root == null ? 0 : Math.max(maxDepth(root.left), maxDepth(root.right)) + 1;
    }
}
