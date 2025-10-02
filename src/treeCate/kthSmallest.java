package treeCate;

/**
 * 230. 二叉搜索树中第K小的元素
 * 给定一个二叉搜索树的根节点 root ，和一个整数 k ，请你设计一个算法查找其中第 k 小的元素（从 1 开始计数）。
 *
 * 英文：
 * Given the root of a binary search tree, and an integer k, return the kth smallest element in the tree.、
 *
 * 思路：
 * 1. 二叉搜索树的中序遍历是有序的，因此可以通过中序遍历来找到第 k 小的元素。
 * 2. 使用递归的方式进行中序遍历，维护一个计数器，当计数器等于 k 时，返回当前节点的值。
 * * 时间复杂度：O(N)，其中 N 是二叉搜索树的节点数，因为需要遍历所有节点。
 * * 空间复杂度：O(H)，其中 H 是二叉搜索树的高度，最坏情况下为 O(N)，最优情况下为 O(log N)。
 *
 */

public class kthSmallest {
    int count = 0;
    public int kthSmallest(TreeNode root, int k) {
        return inorder(root, k);
    }

    public Integer inorder(TreeNode root, int k) {
        if (root == null) return null;

        Integer left = inorder(root.left, k);
        if (left != null) return left;

        count++;
        if (count == k) return root.val;

        return inorder(root.right, k);
    }

}
