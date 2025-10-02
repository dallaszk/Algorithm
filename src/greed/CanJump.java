package greed;

/**
 * 55. 跳跃游戏
 * 给定一个非负整数数组 nums，你最初位于数组的第一个位置。
 * 数组中的每个元素代表你在该位置可以跳跃的最大长度。
 * 判断你是否能够到达最后一个位置。
 *
 * 示例 1:
 * 输入: nums = [2,3,1,1,4]
 * 输出: true
 * 解释: 可以从第 0 个位置跳到第 1 个位置，然后跳到最后一个位置。
 *
 * 英文：
 * Given an array of non-negative integers nums, you are initially positioned at the first index of the array.
 * Each element in the array represents your maximum jump length at that position.
 * Determine if you are able to reach the last index.
 *
 * 思路:
 * 使用贪心算法，维护一个变量 rightmost，表示当前能到达的最远位置。
 * 遍历数组，如果当前位置 i 小于等于 rightmost，说明可以到达
 * 当前位置 i + nums[i]，更新 rightmost。
 * 最后判断 rightmost 是否大于等于数组的最后一个索引。
 *
 */

public class CanJump {
    public boolean canJump(int[] nums) {
        int rightmost = 0;
        for (int i = 0; i<=rightmost&&i < nums.length; i++) {
            rightmost = Math.max(rightmost, i+nums[i]);
        }
        return (rightmost>=nums.length-1);

    }
}
