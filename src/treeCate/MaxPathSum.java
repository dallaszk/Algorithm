package treeCate;

/**
 * 124.二叉树中的最大路径和
 * <p>
 * 给定一个非空二叉树，返回其最大路径和。
 * 路径被定义为一条从树中任意节点出发，沿着父子节点的连接到达任意节点的序列。该路径至少包含一个节点，并且不一定经过根节点。
 * 例如，给定如下二叉树：
 * 1
 * / \
 * 2   3
 * 返回最大路径和为 6，沿着路径 2 -> 1 -> 3。
 * 注意：此题中路径和是指路径上所有节点的值之和，而不是路径长度。
 * <p>
 * 英文：
 * Given a non-empty binary tree, return the maximum path sum.
 * A path is defined as a sequence of nodes where each pair of adjacent nodes in the sequence has an edge connecting them. A node can only be part of one path, and the path must contain at least one node.
 * The path sum is the sum of the values of the nodes in the path.
 * <p>
 * <p>
 * 思路：
 * 1. 使用递归计算每个节点的最大路径和。
 * 2. 对于每个节点，计算其左子树和右子树的最大路径和，并将其与当前节点的值相加，得到以该节点为根的最大路径和。
 * 3. 更新全局最大路径和。
 * 4. 返回当前节点的最大路径和，供其父节点使用。
 * * 时间复杂度：O(n)，其中 n 是二叉树的节点数。
 * 空间复杂度：O(h)，其中 h 是二叉树的高度，递归调用栈的深度。
 * <p>
 * 核心是注意当前节点的最大路径，与当前节点作为子节点时的贡献是两个不同的值
 * 当前节点的最大路径： max(自己，自己+左边，自己+右边，自己 + 左边 + 右边）
 * 当前节点作为子节点时的贡献：max(自己，自己+左边，自己+右边）
 * 后者相对前者，少了左右都存在的情况。因为作为子节点时，一条路如果同时包含左右，根就被包含了2次，不符合题目只出现一次的限制了。
 */

public class MaxPathSum {
    int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        maxGain(root);
        return maxSum;

    }

    public int maxGain(TreeNode node) {
        if (node == null) return 0;

        int leftGain = Math.max(maxGain(node.left), 0); // 如果左子树的最大路径和小于0，则不考虑左子树
        int rightGain = Math.max(maxGain(node.right), 0); // 如果右子树的最大路径和小于0，则不考虑右子树

        int priceNewPath = node.val + leftGain + rightGain; // 当前节点作为路径的根节点时的最大路径和

        maxSum = Math.max(maxSum, priceNewPath); // 更新全局最大路径和

        return node.val + Math.max(leftGain, rightGain); // 返回当前节点的最大路径和，供其父节点使用
    }
}
