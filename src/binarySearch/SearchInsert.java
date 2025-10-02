package binarySearch;

/**
 * 35. 搜索插入位置
 * 给定一个排序数组和一个目标值，返回目标值在数组中的索引。如果目标值不存在于数组中，返回它将会被按顺序插入的位置。
 * 示例：输入：nums = [1,3,5,6], target = 5 输出：2
 * 英文：Given a sorted array and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.
 *
 * 思路：使用二分查找来找到目标值的索引或插入位置。
 * 时间复杂度：O(log n)，空间复杂度：O(1)。
 */

public class SearchInsert {
    public int searchInsert(int[] nums, int target) {
        if (nums.length == 0) return 0;
        int n = nums.length;
        int left = 0, right = n - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2; // 防止溢出
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }

        }

        return left; // 如果没有找到目标值，left 将是插入位置
    }

}
