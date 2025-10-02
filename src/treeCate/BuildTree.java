package treeCate;

import java.util.HashMap;
import java.util.Map;

/**
 * 105.根据前序和中序遍历结果重建二叉树
 * 给定两个整数数组 preorder 和 inorder ，其中 preorder 是二叉树的先序遍历，inorder 是同一棵树的中序遍历，请你构造并返回这棵树的根节点。
 * 如果存在多个答案，返回其中 任意 一个。
 * 英文：
 * Given two integer arrays preorder and inorder where preorder is the preorder traversal of a binary tree and inorder is the inorder traversal of the same tree, construct and return the root of the binary tree.
 * * 思路：
 * 1. 前序遍历的第一个元素是根节点。
 * 2. 在中序遍历中找到根节点的位置，可以确定左子树和右子树的范围。
 * * 3. 使用递归构建左子树和右子树。
 * * 时间复杂度：O(N)，其中 N 是二叉树的节点数，因为需要遍历所有节点。
 * * 空间复杂度：O(N)，用于存储中序遍历的索引映射和递归调用栈。
 */

//递归，map记录根节点的位置
public class BuildTree {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null) {
            return null;
        }

        Map<Integer, Integer> inorderIdx = new HashMap<>(inorder.length);

        TreeNode root = new TreeNode(preorder[0]);
        for (int i = 0; i < preorder.length; i++) {
            inorderIdx.put(inorder[i], i); //记录中序遍历中每个节点的索引
        }
        return build(0, preorder.length - 1, 0, inorder.length - 1, preorder, inorder, inorderIdx);

    }

    public TreeNode build(int preLeft, int preRight, int inLeft, int inRight, int[] preorder, int[] inorder,
                          Map<Integer, Integer> inorderIdx) {
        if (preLeft > preRight)
            return null;
        int rootVal = preorder[preLeft];  //前序遍历的第一个节点是根节点
        TreeNode root = new TreeNode(rootVal);
        int idx = inorderIdx.get(rootVal); //根据根节点的值找到在中序遍历中的索引
        int leftSize = idx - inLeft; //左子树的个数
        root.left = build(preLeft + 1, preLeft + leftSize, inLeft, idx - 1, preorder, inorder, inorderIdx); //左子树
        root.right = build(preLeft + leftSize + 1, preRight, idx + 1, inRight, preorder, inorder, inorderIdx); //右子树
        return root;
    }

}
