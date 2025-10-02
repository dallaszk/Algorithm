package treeCate;

public class IsValidBST {
    Integer pre = null;
    public boolean isValidBST(TreeNode root) {
        boolean leftResult = true, rightResult = true;
        if (root.left != null) {
            leftResult = isValidBST(root.left);
        }
        if (pre == null || pre < root.val) {
            pre = root.val;
        } else {
            return false;
        }

        if (root.right != null) {
            rightResult = isValidBST(root.right);
        }

        return leftResult && rightResult;

    }
}
