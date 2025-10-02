package treeCate;

/**
 * 108.将有序数组转换为二叉搜索树
 * 将一个按照升序排列的有序数组，转换为一棵高度平衡的二叉搜索树。
 * <p>
 * 英文：
 * Given an array where elements are sorted in ascending order, convert it to a height balanced BST.
 * <p>
 * 思路：中序遍历+递归
 * 1. 取数组中间元素作为根节点。
 * 2. 左半部分递归构建左子树，右半部分递归构建右子树。
 */

public class SortedArrayToBST {
    public TreeNode sortedArrayToBST(int[] nums) {
        int n = nums.length;
        if (n == 0) return null;
        if (n == 1) return new TreeNode(nums[0]);
        return helper(nums, 0, n - 1);

    }

    public TreeNode helper(int[] nums, int left, int right) {
        if (left > right) return null;
        int mid = (left + right) / 2; // 取中间索引

        TreeNode root = new TreeNode(nums[mid]); // 取中间元素作为根节点
        root.left = helper(nums, left, mid - 1); // 左半部分递归构建左子树
        root.right = helper(nums, mid + 1, right); // 右半部分递归构建右子树

        return root;
    }
}
