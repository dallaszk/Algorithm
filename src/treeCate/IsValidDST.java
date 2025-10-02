package treeCate;

/**
 * 98.验证二叉搜索树
 * 给定一个二叉树，判断其是否是一个有效的二叉搜索树。
 * 英文：
 * Given a binary tree, determine if it is a valid binary search tree (BST).
 * * 思路：
 * 1. 二叉搜索树的特点是：对于每个节点，左子树的所有节点值小于该节点值，右子树的所有节点值大于该节点值。
 * 2. 使用递归或迭代方法遍历树，检查每个节点是否满足上述条件。
 * 3. 可以使用一个辅助函数，传入当前节点的值范围（最小值和最大值），在遍历过程中更新这个范围。
 */

public class IsValidDST {
    public boolean isValidBST(TreeNode root) {
        return helper(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean helper(TreeNode node, long min, long max) {
        if (node == null) return true;
        if (node.val <= min || node.val >= max) return false; // 检查当前节点值是否在合法范围内
        return helper(node.left, min, node.val) && helper(node.right, node.val, max); // 递归检查左子树和右子树,左子树的最大值只会比根节点小，右子树的最小值只会比根节点大。
    }
}
