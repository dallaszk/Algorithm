package backtracking;

/**
 * 416. 分割等和子集
 * 给定一个非空的整数数组 nums，判断是否可以将这个数组分割成两个子集，使得两个子集的元素和相等。
 * 示例：输入：nums = [1,5,11,5] 输出：true
 * 英文：Given a non-empty array nums containing only positive integers, find if the array can be partitioned into two subsets such that the sum of elements in both subsets is equal.
 *
 * 思路：使用回溯算法尝试分割数组，记录已经尝试过的路径以避免重复计算。
 * 时间复杂度：O(2^n)，空间复杂度：O(n)。
 */

public class CutCanPartition {
    boolean[] badSum;  //标记走不通的路径

    public boolean canPartition(int[] nums) {
        int sum = 0, max = 0;
        for (int n : nums) { //计算总和以及其中最大值，目的：排除不必要的情况
            sum += n;
            max = Math.max(max, n);
        }
        int half = sum / 2;
        badSum = new boolean[half + 1];
        if (sum % 2 != 0 || max > half) {
            return false;
        }

        return backtracking(nums, 0, 0, half);
    }

    private boolean backtracking(int[] nums, int startIndex, int current, int half) {
        if (current == half) {
            return true;
        }
        if (current > half || badSum[current]) { //我曾经尝试过让某一条路径走到 cur，但它无法继续达到目标（half），以后只要再走到这个 cur，我就不用再试了
            return false;
        }

        for (int i = startIndex; i < nums.length; i++) {
            current += nums[i];
            if (backtracking(nums, i + 1, current, half)) { //如果走得通返回true
                return true;
            }
            current -= nums[i]; //撤销操作
            badSum[current] = true; //标记走不通
        }

        //都走不通返回false
        return false;
    }
}
