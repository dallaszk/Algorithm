package dynamicProgramming;

/**
 * 给你一个整数数组 prices ，其中 prices[i] 是某支股票第 i 天的价格。
 * 在每一天，你可以决定是否购买和/或出售股票。你在任何时候 最多 只能持有 一股 股票。
 * 你也可以先购买，然后在 同一天
 *
 * **/

public class MaxProfit {
    public int maxProfit(int[] prices) {
        int dp = prices[0];
        int gap = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] - dp > gap) {
                gap = prices[i] - dp;
            }
            dp = Math.min(prices[i], dp);
        }

        return gap;
    }
}
