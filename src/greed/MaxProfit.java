package greed;

/**
 * 121. 买卖股票的最佳时机
 * 给定一个整数数组 prices，其中第 i 个元素代表了第 i 天的股票价格。你只能选择某一天买入股票，并选择在未来的某一天卖出股票。
 * 计算你所能获取的最大利润。如果你不能获取任何利润，返回 0。
 * 示例 1:
 * 输入: prices = [7,1,5,3,6,4]
 * 输出: 5
 * 解释: 在第 2 天（股票价格 = 1）的时候买入，在第 5 天（股票价格 = 6）的时候卖出，最大利润 = 6 - 1 = 5。
 * 注意利润不能是负数。
 *
 * 英文：
 * Given an integer array prices where prices[i] is the price of a given stock on the ith day.
 * Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.
 *
 * 思路：
 * 记录比当前价格小的最小值
 */

public class MaxProfit {
    public int maxProfit(int[] prices) {
        int pre = prices[0], ans = 0;
        for (int price:prices) {
            ans = Math.max(ans, price-pre);
            pre = Math.min(pre, price);
        }

        return ans;
    }
}
