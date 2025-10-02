package dynamicProgramming;

/**
 * 152.乘积最大子数组
 * 给你一个整数数组 nums ，请你找出数组中乘积最大的连续子数组（该子数组中至少包含一个数字），并返回该子数组所对应的乘积。
 *
 * 示例 1:
 * 输入: nums = [2,3,-2,4]
 * 输出: 6
 * 解释: 子数组 [2,3] 有最大乘积 6。
 *
 * 示例 2:
 * 输入: nums = [-2,0,-1]
 * 输出: 0
 * 解释: 结果不能为 2, 因为 [-2,-1] 不是子数组。
 *
 * 英文：
 * Given an integer array nums, find a contiguous non-empty subarray within the array that has the largest product,
 * and return the product.
 *
 * 思路：
 * 动态规划，维护两个变量maxF和minF，分别表示以当前元素结尾的最大乘积和最小乘积(遇到负数时最小乘积可能变为最大乘积)
 */

public class MaxProduction {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int maxF = nums[0], minF = nums[0], ans = nums[0];

        for (int i = 1; i < n; i++) {
            int mx = maxF, mn = minF;
            maxF = Math.max(nums[i], Math.max(mx * nums[i], mn * nums[i]));
            minF = Math.min(nums[i], Math.min(mx * nums[i], mn * nums[i]));
            ans = Math.max(ans, maxF);
        }
        return ans;
    }
}
