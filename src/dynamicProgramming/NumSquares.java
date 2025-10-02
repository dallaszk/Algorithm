package dynamicProgramming;

/**
 * 279. 完全平方数
 * 给定正整数 n，找到若干个完全平方数（比如 1, 4, 9, 16, ...）使得它们的和等于 n。你需要让组成和的完全平方数的个数最少。
 * 示例 1:
 * 输入: n = 12
 * 输出: 3
 * 解释: 12 = 4 + 4 + 4.
 * 示例 2:
 * 输入: n = 13
 * 输出: 2
 * 解释: 13 = 4 + 9.
 *
 * 英文描述：
 * Given a positive integer n, find the least number of perfect square numbers (for example,
 * 1, 4, 9, 16, ...) which sum to n.
 *
 * 思路：使用动态规划的方法，dp[i]表示数字i所需的最少完全平方数个数。对于每个数字i，遍历所有小于等于i的完全平方数j*j，更新dp[i]的值为dp[i - j*j] + 1的最小值。
 * 时间复杂度：O(n*sqrt(n))，空间复杂度：O(n)。
 *
 */

public class NumSquares {
    public int numSquares(int n) {
        int[] dp = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            int minn = Integer.MAX_VALUE;
            for (int j = 1; j * j <= i; j++) {
                minn = Math.min(minn, dp[i - j * j]);
            }
            dp[i] = minn + 1;
        }

        return dp[n];

    }
}
