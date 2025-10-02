package dpmoreD;

/**
    * 64.最小路径和
    * 给定一个包含非负整数的 m x n 网格 grid ，请找出一条从左上角到右下角的路径，使得路径上的数字总和为最小。
    * 说明：每次只能向下或者向右移动一步。
    *
    * 示例 1：
    * 输入：grid = [[1,3,1],[1,5,1],[4,2,1]]
    * 输出：7
    * 解释：因为路径 1→3→1→1→1 的总和最小。
    *
    * 示例 2：
    * 输入：grid = [[1,2,3],[4,5,6]]
    * 输出：12
    *
    * 英文：
    * Given a m x n grid filled with non-negative numbers, find a path from top left to bottom right which minimizes the sum of all numbers along its path.
    * Note: You can only move either down or right at any point in time.
    *
    * 思路：
    * 动态规划，dp[j]表示到达位置(i,j)的最小路径和，状态转移方程：dp[j] = Math.min(dp[j], dp[j-1]) + grid[i][j]
    */

public class MinPathSum {
    public int minPathSum(int[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int m = grid.length, n = grid[0].length;
        int[] dp = new int[n];

        for (int i = 0; i < m; i++) {
            // 处理第一列
            dp[0] += grid[i][0];
            for (int j = 1; j < n; j++) {
                dp[j] = (i > 0 ? Math.min(dp[j], dp[j - 1]) : dp[j - 1]) + grid[i][j]; // 状态转移方程
            }
        }

        return dp[n - 1];
    }
}
