package strs;

/**
 * 给定一个长度为 n 的整数数组 nums，返回一个长度为 n 的数组 answer，其中 answer[i] 等于 nums 中除 nums[i] 之外的所有元素的乘积。
 * * 不能使用除法。
 * * 示例 1:
 * * 输入: nums = [1,2,3,4]
 * * 输出: [24,12,8,6]
 * * 英文：
 * * Product of Array Except Self
 * * Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].
 * * The product of any prefix or suffix of nums is guaranteed to fit in a 32
 * * -bit integer.
 * * * You must write an algorithm that runs in O(n) time and without using the division operation.
 * * 思路：
 * * 使用两个数组，一个存储左侧的乘积，一个存储右侧的乘积。
 * * 最终结果为左侧乘积和右侧乘积的乘积。
 * * 也可以使用一个数组来存储结果，先计算左侧乘积，然后再计算右侧乘积。
 * * 时间复杂度 O(n)，空间复杂度 O(1)（不考虑输出数组）。
 */

public class ProductExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int length = nums.length;
        int[] answer = new int[length];

        answer[0] = 1;
        for (int i = 1; i < length; i++) {
            answer[i] = nums[i - 1] * answer[i - 1]; // 计算左侧的乘积
        }

        int R = 1; // 右侧乘积的初始值为1
        for (int i = length - 1; i >= 0; i--) {
            answer[i] = answer[i] * R; // 将左侧乘积与右侧乘积相乘
            R *= nums[i];
        }

        return answer;
    }
}
