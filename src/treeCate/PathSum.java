package treeCate;

import java.util.HashMap;
import java.util.Map;

/**
 * 437. 路径总和 III
 * 给定一个二叉树的根节点 root ，和一个整数 targetSum ，求该二叉树里节点值之和等于 targetSum 的 路径 的数目。
 * 路径 不需要从根节点开始，也不需要在叶子节点结束，但路径方向必须是向下的（只能从父节点到子节点）。
 * <p>
 * 英文：
 * Given the root of a binary tree and an integer targetSum, return the number of paths where the sum of the values along the path equals targetSum.
 * The path does not need to start or end at the root or a leaf, but it must go downwards (i.e., traveling only from parent nodes to child nodes).
 * <p>
 * 思路：
 * 1. 使用前缀和（Prefix Sum）技术来记录从根节点到当前节点的路径和。
 * 2. 使用哈希表来存储每个前缀和出现的次数。
 * 3. 对于每个节点，计算当前路径和减去目标和，查看哈希表中是否存在该值，如果存在则说明找到了符合条件的路径。
 * 4. 在递归遍历子节点时，更新哈希表中的前缀和计数，并在返回时进行回溯。
 * <p>
 * 时间复杂度：O(N)，其中 N 是二叉树的节点数，因为每个节点只被访问一次。
 * 空间复杂度：O(H)，其中 H 是二叉树的高度，最坏情况下为 O(N)。
 */

public class PathSum {
    public int pathSum(TreeNode root, long targetSum) {
        if (root == null) {
            return 0;
        }

        int ret = rootSum(root, targetSum);
        ret += pathSum(root.left, targetSum);
        ret += pathSum(root.right, targetSum);
        return ret;

    }

    public int rootSum(TreeNode root, long targetSum) {
        int ret = 0;
        if (root == null) return 0;
        int val = root.val;
        if (val == targetSum) ret++;
        ret += rootSum(root.left, targetSum - val);
        ret += rootSum(root.right, targetSum - val);

        return ret;
    }

    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> prefix = new HashMap<Long, Integer>();
        prefix.put(0L, 1);
        return dfs(root, prefix, 0, targetSum);

    }

    public int dfs(TreeNode root, Map<Long, Integer> prefix, long curr, int targetSum) {
        if (root == null) return 0;
        int ret = 0;

        curr += root.val;
        ret = prefix.getOrDefault(curr - targetSum, 0); // 找到符合条件的路径数
        prefix.put(curr, prefix.getOrDefault(curr, 0) + 1); // 更新前缀和计数
         // 继续递归遍历子节点
        ret += dfs(root.left, prefix, curr, targetSum); // 继续递归遍历子节点
        ret += dfs(root.right, prefix, curr, targetSum); // 继续递归遍历子节点
        prefix.put(curr, prefix.getOrDefault(curr, 0) - 1); // 回溯，移除当前前缀和

        return ret;
    }
}
