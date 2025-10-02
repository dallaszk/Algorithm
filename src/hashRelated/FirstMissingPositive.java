package hashRelated;

/**
 * 给你一个未排序的整数数组 nums ，请你找出其中没有出现的最小的正整数。
 * <p>
 * 示例 1:
 * 输入: nums = [1,2,0]
 * 输出: 3
 * <p>
 * 英文：
 * First Missing Positive
 * Given an unsorted integer array nums, return the smallest missing positive integer.
 * * 思路：
 * * 使用原地哈希的方式，将每个数字放到它应该在的位置上。
 * * * 首先将所有小于等于0的数字替换为n+1（n为数组长度），因为这些数字不可能是最小的正整数。
 * * * 然后遍历数组，将每个数字放到它应该在的位置上，即nums[i]应该放在nums[nums[i]-1]的位置上。
 * * * 最后再次遍历数组，如果某个位置的数字不是负数，则说明该位置的索引+1就是最小的缺失正整数。
 * * 时间复杂度 O(n)，空间复杂度 O(1)。
 */

public class FirstMissingPositive {

    //原地哈希的思想
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {  //负数不可能是最小的正整数，所以将其替换为n+1
            if (nums[i] <= 0) {
                nums[i] = n + 1;
            }
        }

        for (int i = 0; i < n; i++) {
            int num = Math.abs(nums[i]);
            if (num <= n) {
                nums[num - 1] = -Math.abs(nums[num - 1]);  //将数字放到它应该在的位置上，并标记为负数
            }
        }

        for (int i = 0; i < n; i++) { //遍历数组，找到第一个不是负数的位置，说明该位置的索引+1就是最小的缺失正整数
            if (nums[i] > 0) {
                return i + 1;
            }
        }

        return n + 1; //如果所有位置都是负数，则说明1到n都存在，返回n+1
    }

    //替换的思想，把他放到对应的位置上
    public int firstMissingPositive2(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) { //放到对应位置除了本身就在对应位置上的情况以及不可能是的
                int temp = nums[nums[i] - 1];
                nums[nums[i] - 1] = nums[i];
                nums[i] = temp;
            }
        }

        for (int i = 0; i < n; i++) { //遍历数组，找到第一个不是i+1的位置
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return n + 1; //如果所有位置都是i+1，则说明1到n都存在，返回n+1
    }

}
