package dynamicProgramming;

/**
 *
 * 给你一个整数数组 arr，请你将该数组分隔为长度 最多 为 k 的一些（连续）子数组。分隔完成后，每个子数组的中的所有值都会变为该子数组中的最大值。
 *
 * 返回将数组分隔变换后能够得到的元素最大和。本题所用到的测试用例会确保答案是一个 32 位整数。
 *
 *
 */

public class MaxSumAfterPartitioning {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int[] dp = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            for (int j = i, c = 1, max = 0; j >= 0 && c <= k; j--, c++) {
                max = Math.max(max, arr[j]);
                dp[i + 1] = Math.max(dp[i + 1], max * c + dp[j]);
            }
        }
        return dp[arr.length];
    }
}
