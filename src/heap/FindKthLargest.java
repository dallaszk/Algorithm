package heap;

/**
 * 给定一个整数数组 nums 和一个整数 k，请返回数组中第 k 个最大的元素。
 * * 示例 1:
 * * 输入: nums = [3,2,1,5,6,4], k = 2
 * * 输出: 5
 * * 思路：使用快速选择算法（Quickselect）或堆（Heap）来找到第 k 大的元素。
 *
 * 英文：
 * Given an integer array nums and an integer k, return the kth largest element in the array.
 *
 * 思路：
 * 快排的枢轴的右边是比他大的数，左边是比他小的数。
 */

public class FindKthLargest {
    public int findKthLargest(int[] nums, int k) {
        int n = nums.length;
        return quickSelect(nums, 0, n - 1, n - k);

    }

    public int quickSelect(int[] arr, int left, int right, int k) {
        if (left <= right) {
            int pivotIndex = partition(arr, left, right);

            if (pivotIndex == k) {
                return arr[pivotIndex]; // 找到第 k 小
            } else if (pivotIndex > k) {
                return quickSelect(arr, left, pivotIndex - 1, k); // 去左边找
            } else {
                return quickSelect(arr, pivotIndex + 1, right, k); // 去右边找
            }
        }
        return -1; // 理论上不会到这里
    }

    public int partition(int[] nums, int left, int right) {
        int pivotIndex = left + (int) (Math.random() * (right - left + 1));
        swap(nums, left, pivotIndex); // 随机选 pivot，放到最左
        int pivot = nums[left];
        int i = left + 1, j = right;
        while (true) {
            while (i <= j && nums[i] <= pivot)
                i++;
            while (i <= j && nums[j] >= pivot)
                j--;
            if (i >= j)
                break;
            swap(nums, i, j);
        }
        swap(nums, left, j);
        return j;
    }

    // 交换函数
    public void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
