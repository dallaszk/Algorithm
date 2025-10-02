package heap;

public class QuickSort {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 9, 2, 5, 3, 7, 6, 4};
        quickSort(nums, 0, nums.length - 1);
        for (int num : nums) {
            System.out.print(num);
            System.out.print(" ");
        }
    }

    public static int partition(int[] nums, int l, int r) {
        int pivot = nums[l];
        while (l < r) {
            while (l < r && nums[r] >= pivot) r--;
            if (l < r) {
                nums[l] = nums[r];
                l++;
            }

            while (l < r && nums[l] <= pivot) l++;
            if (l < r) {
                nums[r] = nums[l];
                r--;
            }

        }

        nums[l] = pivot;
        return l;
    }

    public static void quickSort(int[] nums, int l, int r) {
        if (l >= r) return;
        int pivotIndex = partition(nums, l, r);
        quickSort(nums, l, pivotIndex - 1);
        quickSort(nums, pivotIndex + 1, r);


    }
}
