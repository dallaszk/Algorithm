package dynamicProgramming;

public class LengthOfSubList {
    public int lengthOfLIS(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int dp[] = new int[nums.length]; // dp[i]表示以nums[i]结尾的最长递增子序列的长度
        int maxLength = 1;
        for (int i = 0; i < nums.length; i++) {
            dp[i] = 1; // 每个元素至少可以组成一个长度为1的子序列
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1); // 更新dp[i]为以nums[i]结尾的最长递增子序列的长度
                }
            }
            maxLength = Math.max(maxLength, dp[i]);
        }
        return maxLength;
    }
}
