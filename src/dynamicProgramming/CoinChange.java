package dynamicProgramming;

import java.util.Arrays;

/**
 * 322.零钱兑换
 * 给你一个整数数组 coins ，表示不同面额的硬币；以及一个整数 amount ，表示总金额。
 * 计算并返回可以凑成总金额所需的 最少的硬币数。如果没有任何一种硬币组合能组成总金额，返回 -1 。
 * 你可以认为每种硬币的数量是无限的。
 *
 * 示例 1：
 * 输入：coins = [1,2,5], amount = 11
 * 输出：3
 * 解释：11 = 5 + 5 + 1
 * 示例 2：
 * 输入：coins = [2], amount = 3
 * 输出：-1
 * 示例 3：
 * 输入：coins = [1], amount = 0
 * 输出：0
 *
 * 英文：
 * Given an integer array coins representing different denominations of coins and
 * an integer amount representing a total amount of money, return the fewest number of coins that you need to make up
 * that amount. If that amount of money cannot be made up by any combination of the coins, return -1.
 *
 * 思路：
 * 动态规划，dp[i]表示金额为i时所需的最少硬币数
 */

public class CoinChange {
    public int coinChange(int[] coins, int amount) {
        if (amount == 0)
            return 0;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, Integer.MAX_VALUE); // 初始化为最大值
        dp[0] = 0;
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (i - coin >= 0 && dp[i - coin] != Integer.MAX_VALUE) { // 如果前一个状态可达
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1); // 状态转移方程
                }
            }
        }
        return dp[amount] == Integer.MAX_VALUE ? -1 : dp[amount]; // 如果不可达，返回-1

    }

}
