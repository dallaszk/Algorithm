package greed;

/**
 * 45. 跳跃游戏 II
 * 给定一个非负整数数组 nums，你最初位于数组的第一个位置。
 * 数组中的每个元素代表你在该位置可以跳跃的最大长度。
 * 你的目标是使用最少的跳跃次数到达数组的最后一个位置。
 *
 * 示例 1:
 * 输入: nums = [2,3,1,1,4]
 * 输出: 2
 * 解释: 可以从第 0 个位置跳到第 1 个位置，然后跳到最后一个位置。
 *
 * 英文：
 * Given an array of non-negative integers nums, you are initially positioned at the first index of the array.
 * Each element in the array represents your maximum jump length at that position.
 * Your goal is to reach the last index in the minimum number of jumps.
 *
 * 思路:
 * 使用贪心算法，维护一个变量 end，表示当前能跳到的最远位置。
 * 遍历数组，如果当前位置 i 等于 end，说明需要增加跳跃次数，并更新 end 为 maxPosition。
 */

public class Jump {
    public int jump(int[] nums) {
        int length = nums.length;
        int end = 0;
        int maxPosition = 0;
        int steps = 0;
        for (int i = 0; i < length - 1; i++) {
            maxPosition = Math.max(maxPosition, i + nums[i]);  //每次在上次能跳到的范围（end）内选择一个能跳的最远的位置（也就是能跳到maxPosition位置的点）作为下次的起跳点 (end)
            if (i == end) {
                end = maxPosition;
                steps++;
            }
        }
        return steps;
    }
}
