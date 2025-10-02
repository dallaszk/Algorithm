package dynamicProgramming;

import java.util.Arrays;

/**
 * 639.解码方法 II
 * 一条包含字母 A-Z 的消息通过以下映射进行了 编码 ：
 * 'A' -> "1"
 * 'B' -> "2"
 * ...
 * 'Z' -> "26"
 * 除了数字，编码消息还可能包含 '*' 字符，字符 '*' 可以表示从 '1' 到 '9' 的任意一个数字（不包括 '0'）。
 * 给你一个只含数字和 '*' 字符的字符串 s ，请计算并返回 解码 该字符串的方法数。
 * 由于答案可能非常大，返回对 10^9 + 7 取余 后的结果。
 *
 * 示例 1：
 * 输入：s = "*"
 * 输出：9
 * 解释：字符串可以表示从 '1' 到 '9' 的任何一个数字，每个数字都能解码成一个字母，所以总共有 9 种解码方法。
 *
 * 示例 2：
 * 输入：s = "1*"
 * 输出：18
 * 解释：字符串可以表示 "11"、"12"、"13"、"14"、"15"、"16"、"17"、"18" 和 "19" 中的任何一个数字。
 * 每个数字都能解码成两个字母（例如， "11" -> "AA"， "12" -> "AB"，...， "19" -> "AI"），
 * 或者一个字母（例如， "11" -> "K"， "12" -> "L"，...， "19" -> "S"）。
 * 因此，总共有 9 + 9 = 18 种解码方法。
 *
 * 示例 3：
 * 输入：s = "2*"
 * 输出：15
 * 解释：字符串可以表示 "21"、"22"、"23"、"24"、"25" 和 "26" 中的任何一个数字。
 * 每个数字都能解码成两个字母（例如， "21" -> "BA"， "22" -> "BB"，...， "26" -> "BF"），
 * 或者一个字母（例如， "21" -> "U"， "22" -> "V"，...， "26" -> "Z"）。
 * 因此，总共有 6 + 9 = 15 种解码方法。
 *
 * 英文：
 * A message containing letters from A-Z is being encoded to numbers using the following mapping:
 * 'A' -> "1"
 * 'B' -> "2"
 * ...
 * 'Z' -> "26"
 * In addition to the digits, the encoded message may also contain the '*' character, which can
 * represent any digit from '1' to '9' (i.e., '0' is not included).
 * Given a string s containing digits and the '*' character, return the number of ways to decode it.
 * Since the answer may be very large, return it modulo 10^9 + 7
 * *
 * * 思路：
 * * 方法一：暴力递归，尝试每一种解码方案
 * * 方法二：记忆化搜索，优化暴力递归
 * * 方法三：动态规划，dp[i]表示s的第i个字符及
 * 其之后的字符有多少种解码方案
 * * 方法四：动态规划+空间压缩
 * */

public class DecodeWaysII {
    // 没有取模逻辑
    // 最自然的暴力尝试
    public static int numDecodings1(String str) {
        return f1(str.toCharArray(), 0);
    }

    // s[i....] 有多少种有效转化
    public static int f1(char[] s, int i) {
        if (i == s.length) {
            return 1;
        }
        if (s[i] == '0') {
            return 0;
        }
        // s[i] != '0'
        // 2) i想单独转
        int ans = f1(s, i + 1) * (s[i] == '*' ? 9 : 1);
        // 3) i i+1 一起转化 <= 26
        if (i + 1 < s.length) {
            // 有i+1位置
            if (s[i] != '*') {
                if (s[i + 1] != '*') {
                    // num num
                    //  i  i+1
                    if ((s[i] - '0') * 10 + s[i + 1] - '0' <= 26) {
                        ans += f1(s, i + 2);
                    }
                } else {
                    // num  *
                    //  i  i+1
                    if (s[i] == '1') {
                        ans += f1(s, i + 2) * 9;
                    }
                    if (s[i] == '2') {
                        ans += f1(s, i + 2) * 6;
                    }
                }
            } else {
                if (s[i + 1] != '*') {
                    // *  num
                    // i  i+1
                    if (s[i + 1] <= '6') {
                        ans += f1(s, i + 2) * 2;
                    } else {
                        ans += f1(s, i + 2);
                    }
                } else {
                    // *  *
                    // i  i+1
                    // 11 12 ... 19 21 22 ... 26 -> 一共15种可能
                    // 没有10、20，因为*只能变1~9，并不包括0
                    ans += f1(s, i + 2) * 15;
                }
            }
        }
        return ans;
    }

    public static long mod = 1000000007;

    public static int numDecodings2(String str) {
        char[] s = str.toCharArray();
        long[] dp = new long[s.length];
        Arrays.fill(dp, -1);
        return (int) f2(s, 0, dp);
    }

    public static long f2(char[] s, int i, long[] dp) {
        if (i == s.length) {
            return 1;
        }
        if (s[i] == '0') {
            return 0;
        }
        if (dp[i] != -1) {
            return dp[i];
        }
        long ans = f2(s, i + 1, dp) * (s[i] == '*' ? 9 : 1);
        if (i + 1 < s.length) {
            if (s[i] != '*') {
                if (s[i + 1] != '*') {
                    if ((s[i] - '0') * 10 + s[i + 1] - '0' <= 26) {
                        ans += f2(s, i + 2, dp);
                    }
                } else {
                    if (s[i] == '1') {
                        ans += f2(s, i + 2, dp) * 9;
                    }
                    if (s[i] == '2') {
                        ans += f2(s, i + 2, dp) * 6;
                    }
                }
            } else {
                if (s[i + 1] != '*') {
                    if (s[i + 1] <= '6') {
                        ans += f2(s, i + 2, dp) * 2;
                    } else {
                        ans += f2(s, i + 2, dp);
                    }
                } else {
                    ans += f2(s, i + 2, dp) * 15;
                }
            }
        }
        ans %= mod;
        dp[i] = ans;
        return ans;
    }

    public static int numDecodings3(String str) {
        char[] s = str.toCharArray();
        int n = s.length;
        long[] dp = new long[n + 1];
        dp[n] = 1;
        for (int i = n - 1; i >= 0; i--) {
            if (s[i] != '0') {
                dp[i] = (s[i] == '*' ? 9 : 1) * dp[i + 1];
                if (i + 1 < n) {
                    if (s[i] != '*') {
                        if (s[i + 1] != '*') {
                            if ((s[i] - '0') * 10 + s[i + 1] - '0' <= 26) {
                                dp[i] += dp[i + 2];
                            }
                        } else {
                            if (s[i] == '1') {
                                dp[i] += dp[i + 2] * 9;
                            }
                            if (s[i] == '2') {
                                dp[i] += dp[i + 2] * 6;
                            }
                        }
                    } else {
                        if (s[i + 1] != '*') {
                            if (s[i + 1] <= '6') {
                                dp[i] += dp[i + 2] * 2;
                            } else {
                                dp[i] += dp[i + 2];
                            }
                        } else {
                            dp[i] += dp[i + 2] * 15;
                        }
                    }
                }
                dp[i] %= mod;
            }
        }
        return (int) dp[0];
    }

    public static int numDecodings4(String str) {
        char[] s = str.toCharArray();
        int n = s.length;
        long cur = 0, next = 1, nextNext = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (s[i] != '0') {
                cur = (s[i] == '*' ? 9 : 1) * next;
                if (i + 1 < n) {
                    if (s[i] != '*') {
                        if (s[i + 1] != '*') {
                            if ((s[i] - '0') * 10 + s[i + 1] - '0' <= 26) {
                                cur += nextNext;
                            }
                        } else {
                            if (s[i] == '1') {
                                cur += nextNext * 9;
                            }
                            if (s[i] == '2') {
                                cur += nextNext * 6;
                            }
                        }
                    } else {
                        if (s[i + 1] != '*') {
                            if (s[i + 1] <= '6') {
                                cur += nextNext * 2;
                            } else {
                                cur += nextNext;
                            }
                        } else {
                            cur += nextNext * 15;
                        }
                    }
                }
                cur %= mod;
            }
            nextNext = next;
            next = cur;
            cur = 0;
        }
        return (int) next;
    }
}
