package dynamicProgramming;

/**
 * 416.分割等和子集
 * 给你一个 只包含正整数 的 非空 数组 nums 。请你判断是否可以将这个数组分割成两个子集，使得两个子集的元素和相等。
 *
 * 示例 1：
 * 输入：nums = [1,5,11,5]
 * 输出：true
 * 解释：数组可以分割成 [1, 5, 5] 和 [11] 。
 *
 * 示例 2：
 * 输入：nums = [1,2,3,5]
 * 输出：false
 * 解释：数组不能分割成两个元素和相等的子集。
 *
 * 英文：
 * Given a non-empty array nums containing only positive integers, find if the array can be partitioned into two subsets such that the sum of elements in both subsets is equal.
 *
 * 思路：
 * 动态规划，转换为0-1背包问题，目标和为sum/2，dp[j]表示容量为j的背包能否被填满
 */

public class CanPartition {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int num : nums) sum += num;
        if (sum % 2 == 1) return false;

        int target = sum / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        for (int num : nums) {
            for (int j = target; j >= num; j--) {
                dp[j] = dp[j] || dp[j - num]; // 状态转移方程：容量为j的背包能否被填满 = 不放入num能否被填满 || 放入num能否被填满
            }
        }
        return dp[target];
    }

    public boolean canPartition2(int[] nums) {
        int sum = 0;
        for (int num : nums) sum += num;
        if (sum % 2 == 1) return false;

        int target = sum / 2;
        Boolean[][] memo = new Boolean[nums.length][target + 1]; // 存储中间结果，避免重复计算
        return dfs(nums, 0, target, memo);
    }

    private boolean dfs(int[] nums, int index, int target, Boolean[][] memo) {
        if (target == 0) return true;             // 成功找到一组
        if (target < 0 || index == nums.length) return false;  // 越界或失败

        if (memo[index][target] != null) return memo[index][target];

        // 选或不选当前数
        boolean res = dfs(nums, index + 1, target - nums[index], memo)
                || dfs(nums, index + 1, target, memo);

        memo[index][target] = res;
        return res;
    }
}
