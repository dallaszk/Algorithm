package dpmoreD;

/**
 * 5.最长回文子串
 * 给你一个字符串 s，找到 s 中最长的回文子串。
 *
 * 示例 1：
 * 输入：s = "babad"
 * 输出："bab"
 * 解释："aba" 同样是符合题意的答案。
 *
 * 示例 2：
 * 输入：s = "cbbd"
 * 输出："bb"
 *
 * 示例 3：
 * 输入：s = "a"
 * 输出："a"
 *
 * 示例 4：
 * 输入：s = "ac"
 * 输出："a"
 *
 * 英文：
 * Given a string s, return the longest palindromic substring in s.
 *
 * 思路：
 * 动态规划，dp[i][j]表示s[i..j]是否为回文子串，状态转移方程：dp[i][j] = (s[i] == s[j]) && dp[i+1][j-1]
 */

public class LongestPalindrome {
    public String longestPalindrome(String s) {
        int len = s.length();
        int maxLen = 1;
        int begin = 0;
        boolean[][] dp = new boolean[len][len];
        char[] charArray = s.toCharArray();

        for (int j = 0; j < len; j++) {
            char c1 = charArray[j];
            for (int i = 0; i < j; i++) {
                char c2 = charArray[i];
                if (c1 == c2) {
                    if (j - i <= 2)
                        dp[i][j] = true;
                    else if (dp[i + 1][j - 1]) {
                        dp[i][j] = dp[i + 1][j - 1];
                    }

                    if (dp[i][j] && j - i + 1 > maxLen) {
                        maxLen = j - i + 1;
                        begin = i;
                    }
                }
            }

        }

        return s.substring(begin, begin + maxLen);
    }
}
