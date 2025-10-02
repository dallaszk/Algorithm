package dynamicProgramming;

import java.util.Arrays;

/**
 * 983.最低票价
 * 在美国旅行，某些地区的交通系统会提供三种不同类型的乘车票：
 * 1. 一次性乘车票：顾客可以乘坐一天的交通工具。
 * 2. 七天乘车票：顾客可以在连续七天内无限次乘坐交通工具。
 * 3. 三十天乘车票：顾客可以在连续三十天内无限次乘坐交通工具。
 * 假设你计划在一年中的某些特定日子旅行。给你一个数组 days ，其中 days[i] 是你计划旅行的第 i 天（从 1 月 1 日开始的第几天）。每一天，你都必须使用交通工具。
 * 给你一个整数数组 costs ，其中 costs[0] 、costs[1] 和 costs[2] 分别是 一次性乘车票 、七天乘车票 和 三十天乘车票 的价格。
 * 请你返回你想要完成在给定的旅行日程中所需要的最低消费金额。
 *
 * 示例 1：
 * 输入：days = [1,4,6,7,8,20], costs = [2,7,15]
 * 输出：11
 * 解释：例如，这里有一种购买方式，可以让你以最低花费完成旅行计划：
 * 第 1 天，购买一张一次性乘车票，花费 $2，覆盖第 1 天的旅行。
 * 第 3 天，购买一张七天乘车票，花费 $7，覆盖第 4、6、7 和 8 天的旅行。
 * 第 20 天，购买一张一次性乘车票，花费 $2，覆盖第 20 天的旅行。
 * 共计花费 $11。
 *
 * 示例 2：
 * 输入：days = [1,2,3,4,5,6,7,8,9,10,30,31], costs = [2,7,15]
 * 输出：17
 * 解释：例如，这里有一种购买方式，可以让你以最低花费完成旅行计划：
 * 第 1 天，购买一张七天乘车票，花费 $7，覆盖第 1 到第 7 天的旅行。
 * 第 8 天，购买一张七天乘车票，花费 $7，覆盖第
 * 8 到第 14 天的旅行。
 * 第 30 天，购买一张一次性乘车票，花费 $2，覆盖第 30 天的旅行。
 * 第 31 天，购买一张一次性乘车票，花费 $2
 * ，覆盖第 31 天的旅行。
 * 共计花费 $17。
 *
 * 英文：
 * You have planned some train traveling one year in advance. The days of the year in which
 * you will travel are given as an array days. Each day is an integer from 1
 * to 365.
 * Train tickets are sold in three different ways:
 * a 1-day pass is sold for costs[0] dollars;
 * a 7-day pass is sold for costs[1] dollars;
 * a 30-day pass is sold for costs[2] dollars.
 * The passes allow that many days of consecutive travel.
 * For example, if we get a 7-day pass on day 2, then we can travel for 7 days: day 2, 3, 4, 5, 6, 7, and 8.
 * Return the minimum number of dollars you need to travel every day in the given list of days
 *
 * 思路：
 * 方法一：暴力递归，尝试每一种买票方案,每次买完票后跳到下一个需要买票的日子
 * 方法二：记忆化搜索，优化暴力递归
 * 方法三：动态规划，dp[i]表示从第i天开始旅行所需的最低费用
 * 时间复杂度O(N)，空间复杂度O(N)
 */

public class MincostTickets {
    // 无论提交什么方法都带着这个数组      0  1  2
    public static int[] durations = { 1, 7, 30 };

    // 暴力尝试
    public static int mincostTickets1(int[] days, int[] costs) {
        return f1(days, costs, 0);
    }

    // days[i..... 最少花费是多少
    public static int f1(int[] days, int[] costs, int i) {
        if (i == days.length) {
            // 后续已经无旅行了
            return 0;
        }
        // i下标 : 第days[i]天，有一场旅行
        // i.... 最少花费是多少
        int ans = Integer.MAX_VALUE;
        for (int k = 0, j = i; k < 3; k++) {
            // k是方案编号 : 0 1 2
            while (j < days.length && days[i] + durations[k] > days[j]) {
                // 因为方案2持续的天数最多，30天
                // 所以while循环最多执行30次
                // 枚举行为可以认为是O(1)
                j++;
            }
            ans = Math.min(ans, costs[k] + f1(days, costs, j));
        }
        return ans;
    }

    // 暴力尝试改记忆化搜索
    // 从顶到底的动态规划
    public static int mincostTickets2(int[] days, int[] costs) {
        int[] dp = new int[days.length];
        for (int i = 0; i < days.length; i++) {
            dp[i] = Integer.MAX_VALUE;
        }
        return f2(days, costs, 0, dp);
    }

    public static int f2(int[] days, int[] costs, int i, int[] dp) {
        if (i == days.length) {
            return 0;
        }
        if (dp[i] != Integer.MAX_VALUE) {
            return dp[i];
        }
        int ans = Integer.MAX_VALUE;
        for (int k = 0, j = i; k < 3; k++) {
            while (j < days.length && days[i] + durations[k] > days[j]) {
                j++;
            }
            ans = Math.min(ans, costs[k] + f2(days, costs, j, dp));
        }
        dp[i] = ans;
        return ans;
    }

    // 严格位置依赖的动态规划
    // 从底到顶的动态规划
    public static int MAXN = 366;

    public static int[] dp = new int[MAXN];

    public static int mincostTickets3(int[] days, int[] costs) {
        int n = days.length;
        Arrays.fill(dp, 0, n + 1, Integer.MAX_VALUE);
        dp[n] = 0;
        for (int i = n - 1; i >= 0; i--) {
            for (int k = 0, j = i; k < 3; k++) {
                while (j < days.length && days[i] + durations[k] > days[j]) {
                    j++;
                }
                dp[i] = Math.min(dp[i], costs[k] + dp[j]);
            }
        }
        return dp[0];
    }


}
