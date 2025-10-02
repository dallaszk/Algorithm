package binarySearch;

/**
 * 34. 在排序数组中查找元素的第一个和最后一个位置
 * 给你一个按照非递减顺序排列的整数数组 nums，和一个目标值 target。请你找出给定目标值在数组中的开始位置和结束位置。
 *
 * 如果数组中不存在目标值 target，返回 [-1, -1]。
 *
 * 你必须设计并实现时间复杂度为 O(log n) 的算法解决此问题。
 * 英文：
 * Given an array of integers nums sorted in non-decreasing order, find the starting and ending position of a given target value.
 * If target is not found in the array, return [-1, -1].
 * You must write an algorithm with O(log n) runtime complexity.
 *
 * 思路：
 * 1. 使用二分查找找到目标值的一个位置。
 * 2. 然后向左和向右扩展，找到目标值的
 * 第一个和最后一个位置。
 * 3. 返回结果。
 * 时间复杂度：O(log n)。
 * 空间复杂度：O(1)。
 */

public class SearchRange {
    public int[] searchRange(int[] nums, int target) {
        if (nums.length == 0)
            return new int[] { -1, -1 };
        int[] res = new int[] { -1, -1 };
        int index = BinarySearchIndex(nums, target);
        if (index == -1) {
            return res;
        } else {
            int left = index, right = index;
            while (left >= 0 && nums[left] == target) { // 向左扩展
                left--;
            }
            while (right < nums.length && nums[right] == target) { // 向右扩展
                right++;
            }
            res[0] = left + 1;
            res[1] = right - 1;

            return res;
        }

    }

    public int BinarySearchIndex(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2; // 防止溢出
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1; // 如果没有找到目标值，返回 -1
    }
}
