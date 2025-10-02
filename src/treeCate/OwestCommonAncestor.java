package treeCate;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * 236. Lowest Common Ancestor of a Binary Tree
 * 给定一个二叉树, 找到该树中两个指定节点的最近公共祖先。
 *
 * 百度百科中最近公共祖先的定义为：“对于有根树 T 的两个节点 p、q，最近公共祖先表示为一个节点 x，满足 x 是 p、q 的祖先且 x 的深度尽可能大（一个节点也可以是它自己的祖先）。”
 *
 * 英文：
 * Given a binary tree, find the lowest common ancestor (LCA) of two given nodes in the tree.
 * The lowest common ancestor is defined between two nodes p and q as the lowest node in the tree that has both p and q as descendants (where we allow a node to be a descendant of itself).
 *
 * Example:
 * Input: root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
 * Output: 3
 *
 * 思路：
 * 1. 记录节点的祖先
 * 2. 从 p 开始向上遍历，记录访问过的节点
 * * 3. 从 q 开始向上遍历，找到第一个访问过的节点即为最近公共祖先
 * * 时间复杂度：O(n)，其中 n 是树的节点数。我们需要遍历每个节点来建立父节点映射。
 * * 空间复杂度：O(n)，用于存储父节点映射和访问过的节点集合。
 */

public class OwestCommonAncestor {
    Map<Integer, TreeNode> parent = new HashMap<Integer, TreeNode>();
    Set<Integer> visited = new HashSet<Integer>();

    public void dfs(TreeNode root) {
        if (root.left != null) {
            parent.put(root.left.val, root);
            dfs(root.left);
        }
        if (root.right != null) {
            parent.put(root.right.val, root);
            dfs(root.right);
        }
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        dfs(root);
        while (p != null) { // 从 p 开始向上遍历
            visited.add(p.val); // 记录访问过的节点
            p = parent.get(p.val); // 获取 p 的父节点
        }
        while (q != null) {
            if (visited.contains(q.val)) { // 如果 q 的父节点在访问过的节点中
                return q; // 则 q 即为最近公共祖先
            }
            q = parent.get(q.val);
        }
        return null;
    }
}
