package dynamicProgramming;

/**
 * 300.最长递增子序列
 * 给你一个整数数组 nums ，找到其中最长严格递增子序列的长度。
 * 子序列是由数组派生而来的序列，删除（或不删除）数组中的元素而不改变其余元素的顺序。例如，[3,6,2,7] 是数组 [0,3,1,6,2,2,7] 的子序列。
 *
 * 示例 1：
 * 输入：nums = [10,9,2,5,3,7,101,18]
 * 输出：4
 * 解释：最长递增子序列是 [2,3,7,101]，因此长度为 4 。
 *
 * 示例 2：
 * 输入：nums = [0,1,0,3,2,3]
 * 输出：4
 *
 * 示例 3：
 * 输入：nums = [7,7,7,7,7,7,7]
 * 输出：1
 *
 * 英文：
 * Given an integer array nums, return the length of the longest strictly increasing subsequence.
 * A subsequence is a sequence that can be derived from an array by deleting some or no elements without changing the order of the remaining elements. For example, [3,6,2,7] is a subsequence of the array [0,3,1,6,2,2,7].
 *
 * 思路：
 * 方法一：动态规划，dp[i]表示以nums[i]结尾的最长递增子序列的长度
 * 方法二：贪心+二分查找，维护一个数组tails，tails[i]表示长度为i+1的最长递增子序列的末尾元素的最小值
 */

public class LengthOfLIS {
    //    public int lengthOfLIS(int[] nums) {
    //         int n = nums.length;
    //         int[] dp = new int[n]; // dp[i] 记录以 nums[i] 开始的 LIS 长度
    //         int maxLen = 0;
    //         for (int i = 0; i < n; i++) {
    //             maxLen = Math.max(maxLen, dfs(nums, i, dp));
    //         }
    //         return maxLen;
    //     }

    //     private int dfs(int[] nums, int index, int[] dp) {
    //         if (dp[index] != 0) return dp[index];
    //         int maxLen = 1; // 至少包含自己

    //         for (int j = index + 1; j < nums.length; j++) {
    //             if (nums[j] > nums[index]) {
    //                 maxLen = Math.max(maxLen, 1 + dfs(nums, j, dp)); // 状态转移方程

    //             }
    //         }

    //         dp[index] = maxLen;
    //         return maxLen;
    //     }

    public int lengthOfLIS(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int[] dp = new int[nums.length];
        dp[0] = 1;
        int maxans = 1;
        for (int i = 1; i < nums.length; i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) { //如果nums[i]能接在nums[j]后面
                    dp[i] = Math.max(dp[i], dp[j] + 1); //状态转移方程
                }
            }
            maxans = Math.max(maxans, dp[i]); //更新最大值
        }
        return maxans;
    }


}
