package specialSkill;

import java.util.Arrays;

/**
 * 169.多数元素
 * 给定一个大小为 n 的数组，找到其中的多数元素。多数元素是指在数组中出现次数 大于 ⌊ n/2 ⌋ 的元素。
 *
 * 你可以假设数组是非空的，并且给定的数组总是存在多数元素。
 *
 * 示例 1：
 * 输入：[3,2,3]
 * 输出：3
 *
 * 示例 2：
 * 输入：[2,2,1,1,1,2,2]
 * 输出：2
 *
 * 英文：
 * Given an array nums of size n, return the majority element.
 * The majority element is the element that appears more than ⌊ n/2 ⌋ times. You may assume that the majority element always exists in the array.
 *
 * 思路：
 * 排序后中间的数一定是众数
 */

public class majorityElement {
    public int majorityElement(int[] nums) {
        // int maxOccur = nums.length/2;
        // Map<Integer,Integer> map = new HashMap<>();
        // for (int i : nums) {

        // }
        Arrays.sort(nums);
        return nums[nums.length/2];
    }
}
