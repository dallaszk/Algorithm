package treeCate;

/**
 * 543. 二叉树的直径
 * 给你一棵二叉树的根节点，返回该树的 直径 。
 * <p>
 * 二叉树的 直径 是指树中任意两个节点之间最长路径的长度。这条路径可能经过也可能不经过根节点root。
 * 两节点之间路径的 长度 由它们之间边数表示。
 * 示例:
 * * 输入：root = [1,2,3,4,5]
 * * 输出：3
 * <p>
 * 英文：
 * * Given the root of a binary tree, return the length of the diameter of the tree.
 * * The diameter of a binary tree is the length of the longest path between any two nodes in a tree. This path may or may not pass through the root.
 * * The length of a path between two nodes is represented by the number of edges between them.
 * <p>
 * 思路：
 * 用全局变量动态更新直径的长度，用递归计算每个节点左右的高度来更新直径。不断递归求两颗子树的高度，
 */

public class DiameterOfBinaryTree {
    int ans = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        depth(root);
        return ans;

    }

    public int depth(TreeNode node) {
        if (node == null) // 如果节点为空，返回-1
            return -1;
        int L = depth(node.left) + 1; // 左子树的深度加1
        int R = depth(node.right) + 1; // 右子树的深度加1
        ans = Math.max(ans, L + R); // 更新直径，L + R是当前节点的左右子树深度之和
        return Math.max(L, R); // 返回当前节点的最大深度
    }
}
