package dynamicProgramming;

/**
 * 32.最长有效括号
 * 给你一个只包含 '(' 和 ')' 的字符串，找出最长有效（格式正确且连续）括号子串的长度。
 *
 * 示例 1：
 * 输入：s = "(()"
 * 输出：2
 * 解释：最长有效括号子串是 "()"
 *
 * 示例 2：
 * 输入：s = ")()())"
 * 输出：4
 * 解释：最长有效括号子串是 "()()"
 *
 * 示例 3：
 * 输入：s = ""
 * 输出：0
 *
 * 英文：
 * Given a string containing just the characters '(' and ')', find the length of the longest valid (well-formed) parentheses substring.
 *
 * 思路：
 * 动态规划，dp[i]表示以s[i]结尾的最长有效括号子串的长度
 */

public class LongestValidParentheses {
    public int longestValidParentheses(String s) {
        char[] str = s.toCharArray();
        int[] dp = new int[s.length()];
        int maxLen = 0;
        for (int i = 1; i < str.length; i++) {
            if (str[i] == ')') {
                int p = i - dp[i - 1] - 1; // 找到与当前')'匹配的'('的位置
                if (p >= 0 && str[p] == '(') { // 如果匹配成功
                    dp[i] = dp[i - 1] + 2 + (p > 0 ? dp[p - 1] : 0);  // 转移方程：匹配的加上前面匹配的
                }
            }
            maxLen = Math.max(maxLen, dp[i]); // 更新最大长度，动态更新（相当于最后遍历一遍找到最大的）
        }
        return maxLen;

    }

}
