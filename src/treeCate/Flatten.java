package treeCate;

/**
 * 114. 二叉树展开为链表
 * 给你二叉树的根结点 root ，请你将它展开为一个单链表：
 *
 * 展开后的单链表应该同样使用 TreeNode ，其中 right 子指针指向链表中下一个结点，而左子指针始终为 null 。
 * 展开后的单链表应该与二叉树 先序遍历 顺序相同。
 * 英文：
 * Given the root of a binary tree, flatten the tree into a "linked list":
 *
 * The "linked list" should use the same TreeNode type, where the right child pointer points to the next node in the list, and the left child pointer is always null.
 * The "linked list" should be in the same order as a pre-order traversal of the binary tree.
 *
 * 示例：
 *     1
 *    / \
 *   2   5
 *  / \   \
 * 3   4   6
 * ->
 * 1
 *  \
 *   2
 *    \
 *     3
 *      \
 *       4
 *        \
 *         5
 *          \
 *           6
 *
 * 思路：
 * 1. 使用反向先序遍历（右子树 -> 左子树 -> 根节点）来处理二叉树。
 * 2. 在遍历过程中，使用一个指针 preNode 来记录前一个处理的节点。
 * 3. 将当前节点的左子树置为空，并将右子树指
 * 向 preNode。
 * * 4. 更新 preNode 为当前节点。
 * * 时间复杂度：O(N)，其中 N 是二叉树的节点数，因为需要遍历所有节点。
 * * 空间复杂度：O(H)，其中 H 是二叉树的高度，最坏情况下为 O(N)，最优情况下为 O(log N)。
 * * 注意：此方法会修改原二叉树的结构，将其转换为链表形式。
 */

public class Flatten {
    TreeNode preNode;

    //反向先序+尾插
    public void flatten(TreeNode root) {
        if (root == null) return;
        flatten(root.right);  // 先处理右子树
        flatten(root.left);  // 再处理左子树
        root.left = null;  // 将左子树置为空
        root.right = preNode; // 将右子树指向前一个已经处理的节点
        preNode = root; // 更新前一个节点为当前节点
    }

    //找到根节点右子树的前驱（根节点左子树最右边的节点），将右子树挂到前驱节点，根子树左子树挂null,原左子树挂到右子树上，根节点右移
    public void flatten2(TreeNode root) {
        TreeNode curr = root;
        while (curr!=null) {
            if(curr.left!=null){ //左子树为空不需要处理
                TreeNode next = curr.left;
                TreeNode predecessor = next;
                while (predecessor.right!=null) {  // 找到左子树最右边的节点（右子树的前驱节点）
                    predecessor=predecessor.right;
                }
                predecessor.right = curr.right; // 将右子树挂到前驱节点的右子树上
                curr.left=null; // 将左子树置为空
                curr.right = next; // 将左子树挂到右子树上
            }
            curr =  curr.right; // 右子树移动
        }

    }

}
