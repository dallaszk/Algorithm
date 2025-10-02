package specialSkill;

/**
    * 136. 只出现一次的数字
    * 给你一个整数数组 nums ，除某个元素仅出现 一次 外，其余每个元素都恰出现 两次 。请你找出并返回那个只出现了一次的元素。
    *
    * 示例 1 ：
    * 输入：nums = [2,2,1]
    * 输出：1
    *
    * 示例 2 ：
    * 输入：nums = [4,1,2,1,2]
    * 输出：4
    *
    * 示例 3 ：
    * 输入：nums = [1]
    * 输出：1
    *
    * 提示：
    * 1 <= nums.length <= 3 * 10^4
    * -3 * 10^4 <= nums[i] <= 3 * 10^4
    * 除某个元素仅出现 一次 外，其余每个元素都恰出现 两次
    *
    * 进阶：你的算法应该具有线性时间复杂度和不使用额外空间的能力吗？
    *
    * 英文：
    * Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.
    *
    * 思路：
    * 位运算，异或，a^a=0, a^0=a, 异或满足交换律和结合律
    */

public class singleNumber {
    public int singleNumber(int[] nums) {

        int single = 0;

        for (int num : nums) {
            single ^= num;
        }

        return single;

    }

}
