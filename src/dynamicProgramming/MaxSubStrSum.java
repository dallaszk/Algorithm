package dynamicProgramming;

public class MaxSubStrSum {
    public int maxSubStrSum(int[] nums) {
        //动态规划法
        int pre = 0, maxAns = nums[0];
        for (int num : nums) {
            pre = Math.max(pre + num, num);
            maxAns = Math.max(maxAns, pre);
        }
        return maxAns;
    }
}
