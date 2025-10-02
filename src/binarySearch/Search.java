package binarySearch;

/**
 * 33. 搜索旋转排序数组
 * 假设按照升序排序的数组在预先未知的某个点上进行了旋转。
 * (例如，数组 [0,1,2,4,5,6,7] 可能变为 [4,5,6,7,0,1,2])。
 * 请找出其中最小的元素。你可以假设数组中不存在重复元素。
 * 示例：输入：nums = [3,4,5,1,2] 输出：1
 * 英文：Suppose an array sorted in ascending order is rotated at some pivot unknown to you beforehand.
 * (i.e., [0,1,2,4,5,6,7] might become [4,5,6,7,0,1,2]).
 * Find the minimum element. The array may contain duplicates.
 *
 * 思路：使用二分查找来找到旋转点，从而确定最小值。
 * 时间复杂度：O(log n)，空间复杂度：O(1)。
 */

public class Search {
    public int search(int[] nums, int target) {
        int n = nums.length;
        if (n == 0)
            return -1;
        if (n == 1)
            return nums[0] == target ? 0 : -1;
        int l = 0, r = n - 1;

        while (l <= r) {
            int mid = (l + r) / 2;
            if (nums[mid] == target) // 如果找到目标值，直接返回索引
                return mid;
            if (nums[0] <= nums[mid]) { // 判断左半部分是否有序
                if (nums[0] <= target && target < nums[mid]) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            } else { // 右半部分有序
                if (nums[mid] < target && target <= nums[n - 1]) {
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }
        }

        return -1;
    }
}
