package stack;

import java.util.Stack;
/**
 * 给定一个整数数组 temperatures ，表示每天的温度，返回一个数组 answer ，其中 answer[i] 是指对于第 i 天，下一个更高温度出现在几天后。如果气温在这之后都不会升高，请在该位置用 0 来代替。
 *
 * 思路：单调栈
 *
 * Given an array of integers temperatures represents the daily temperatures, return an array answer such that answer[i] is the number of days you have to wait after the ith day to get a warmer temperature. 
 *    If there is no future day for which this is possible, keep answer[i] == 0 instead.
 *
 * Example 1:
 * Input: temperatures = [73,74,75,71,69,72,76,73]
 * Output: [1,1,4,2,1,1,0,0]
 *
 * Example 2:
 * Input: temperatures = [30,40,50,60]
 * Output: [1,1,1,0]
 *
 * Example 3:
 * Input: temperatures = [30,60,90]
 * Output: [1,1,0]
 *
 *
 */

public class DailyTemperatures {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        Stack<Integer> stack = new Stack<>();
        int[] ans = new int[n];
        if (n == 0 || n == 1)
            return ans;

        for (int i = 0; i < n; i++) {
            int temperature = temperatures[i]; // 当前温度
            while (!stack.isEmpty() && temperature > temperatures[stack.peek()]) { // 当前温度大于栈顶温度，说明找到了更高温度
                int top = stack.pop();
                ans[top] = i - top;
            }
            stack.push(i);
        }

        return ans;

    }
}
