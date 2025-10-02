package dynamicProgramming;

/**
 *
 *  给你一个整数数组 nums ，请你找出一个具有最大和的连续子数组（子数组最少包含一个元素），返回其最大和。
 *
 * 子数组是数组中的一个连续部分。
 *
 * * 示例 1:
 * * 输入: nums = [-2,1,-3,4,-1,2,1,-5,4]
 * * 输出: 6
 *
 * 英文：
 * * Maximum Subarray
 * * Given an integer array nums, find the contiguous subarray (containing at least one number) which has the largest sum and return its sum.
 *
 * 思路：
 * * 使用动态规划，维护一个当前子数组的和，如果当前子数组和小于0，则从下一个元素开始重新计算。
 *
 */

public class MaxSubArray {
    public int maxSubArray(int[] nums) {
        int max = nums[0], sum = nums[0];
        for (int i = 1; i < nums.length; i++)
            max = Math.max(max, sum = Math.max(nums[i], sum + nums[i]));
        return max;
    }
}
