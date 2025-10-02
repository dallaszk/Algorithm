package dpmoreD;

/**
 * 62.不同路径
 * 一个机器人位于一个 m x n 网格的左上角 （起始点在下图中标记为“Start” ）。
 * 机器人每次只能向下或者向右移动一步。机器人试图达到网格的右下角（在下图中标记为“Finish”）。
 * 问总共有多少条不同的路径？
 *
 * 示例 1：
 * 输入：m = 3, n = 7
 * 输出：28
 *
 * 示例 2：
 * 输入：m = 3, n = 2
 * 输出：3
 * 解释：从左上角到右下角的路径总共有 3 条。
 * 1. 向下 -> 向下 -> 向右
 * 2. 向下 -> 向右 -> 向下
 * 3. 向右 -> 向下 -> 向下
 *
 * 示例 3：
 * 输入：m = 7, n = 3
 * 输出：28
 *
 * 示例 4：
 * 输入：m = 3, n = 3
 * 输出：6
 *
 * 英文：
 * A robot is located at the top-left corner of a m x n grid (marked 'Start' in the diagram below).
 * The robot can only move either down or right at any point in time. The robot is trying to reach the bottom-right corner of the grid (marked 'Finish' in the diagram below).
 * How many possible unique paths are there?
 *
 * 思路：
 * 动态规划，dp[i][j]表示到达位置(i,j)的路径数，状态转移方程：dp[i][j] = dp[i-1][j] + dp[i][j-1]
 */

public class UniquePaths {
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n]; //滚动数组
        for (int i = 0; i < n; i++)
            dp[i] = 1;
        for (int i = 1; i < m; i++) {
            dp[0] = 1;
            for (int j = 1; j < n; j++) {
                dp[j] += dp[j - 1]; // 状态转移方程：dp[i][j] = dp[i-1][j] + dp[i][j-1]
            }
        }
        return dp[n - 1];
    }
}
