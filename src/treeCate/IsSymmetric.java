package treeCate;

/**
 * 101.对称二叉树
 * 给定一个二叉树，检查它是否是镜像对称的。
 * 例如，二叉树 [1,2,2,3,4,4,3] 是对称的。
 *
 * 英文：
 * Given a binary tree, check whether it is a mirror of itself (i.e., symmetric around its center).
 * For example, the binary tree [1,2,2,3,4,4,3] is symmetric.
 *
 * 思路：
 * 如果同时满足下面的两个条件，两个树互为镜像：
 * 它们的两个根结点具有相同的值
 * 每个树的右子树都与另一个树的左子树镜像对称（左节点的左边与右节点的右边并且左节点的右边与右节点的左边返回的都是true）
 */

public class IsSymmetric {
    public boolean isSymmetric(TreeNode root) {
        if (root == null || (root.left == null && root.right == null))
            return true;

        return check(root.left, root.right);
    }

    public boolean check(TreeNode p, TreeNode q) {
        if (p == null && q == null)
            return true;

        if (p == null || q == null)
            return false;

        return p.val == q.val && check(p.left, q.right) && check(p.right, q.left); //上述的两个条件
    }
}
