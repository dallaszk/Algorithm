package binarySearch;

/**
 * 153.
 *已知一个长度为 n 的数组，预先按照升序排列，经由 1 到 n 次 旋转 后，得到输入数组。例如，原数组 nums = [0,1,2,4,5,6,7] 在变化后可能得到：
 *若旋转 4 次，则可以得到 [4,5,6,7,0,1,2]
 *若旋转 7 次，则可以得到 [0,1,2,4,5,6,7]
 *注意，数组 [a[0], a[1], a[2], ..., a[n-1]] 旋转一次 的结果为数组 [a[n-1], a[0], a[1], a[2], ..., a[n-2]] 。
 *给你一个元素值 互不相同 的数组 nums ，它原来是一个升序排列的数组，并按上述情形进行了多次旋转。请你找出并返回数组中的 最小元素 。
 * 你必须设计一个时间复杂度为 O(log n) 的算法解决此问题。
 *英文：
 * 153. Find Minimum in Rotated Sorted Array
 * Suppose an array of length n sorted in ascending order is rotated between 1 and n times. For example, the array nums = [0,1,2,4,5,6,7] may become:
 * [4,5,6,7,0,1,2] if it was
 * rotated 4 times.
 * [0,1,2,4,5,6,7] if it was rotated 7 times.
 * Notice that rotating an array [a[0], a[1], a[2],
 * ..., a[n-1]] 1 time results in the array [a[n-1], a[0], a[1], a[2], ..., a[n-2]].
 * You are given an integer array nums that was originally sorted in ascending order, then rotated between 1 and n times.
 * Return the minimum element of nums.
 * You must write an algorithm that runs in O(log n) time.
 *
 * 思路：
 * 1. 由于数组是旋转过的升序数组，因此最小值一定在某个旋转点处。
 * 2. 使用二分查找法，比较中间元素与最后一个元素
 * 3. 如果中间元素大于等于最后一个元素，说明最小值在右半部分，因此将左边界移动到中间元素的右边。
 * 4. 如果中间元素小于最后一个元素，说明最小值在
 * 左半部分或中间，因此将右边界移动到中间元素的左边。
 * 5. 在每次迭代中，更新最小值为当前中
 * 间元素和当前最小值的较小者。
 * 6. 最终返回找到的最小值。
 * 时间复杂度：O(log n)
 * 空间复杂度：O(1)
 *
 */

public class FindMin {
    public int findMin(int[] nums) {
        int n = nums.length;
        if (n == 1)
            return nums[0];
        int l = 0, r = n - 1;
        int min = nums[n-1];
        while (l <= r) {
            int mid = l + (r - l) / 2;
            min = Math.min(min, nums[mid]); // 更新最小值
            if (nums[mid] >= nums[n-1]) { // 如果中间元素大于等于最后一个元素，说明最小值在右半部分
                l = mid+1;
            } else { // 如果中间元素小于最后一个元素，说明最小值在左半部分或中间
                r = mid-1;
            }
        }
        return min;
    }
}
