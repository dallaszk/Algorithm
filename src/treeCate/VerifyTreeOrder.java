package treeCate;

//请实现一个函数来判断整数数组 postorder 是否为二叉搜索树的后序遍历结果。

public class VerifyTreeOrder {
    public boolean verifyTreeOrder(int[] postorder) {
        return recur(postorder, 0, postorder.length - 1);
    }

    //数组最后一个为根节点，找第一个比根节点小的元素（划分左右子树），左边的元素都比根节点小，右边的元素都比根节点大（验证是否满足排序树的要求）
    public boolean recur(int[] postorder, int left, int right) {
        if (left >= right) {
            return true;
        }
        int i;
        for (i = right; i >= left; i--) {
            if (postorder[i] < postorder[right]) break;
        }
        for (int j = i; j >= left; j--) {
            if (postorder[j] > postorder[right]) return false;
        }
        return recur(postorder, left, i) && recur(postorder, i + 1, right - 1);
    }
}
