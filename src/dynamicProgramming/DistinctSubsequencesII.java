package dynamicProgramming;

/**
 * 940.不同的子序列 II
 * 给你一个字符串 s ，请你计算并返回 s 的 不同 非空子序列的个数 。由于答案可能很大，请将结果对 10^9 + 7 取余 后返回。
 *
 * 示例 1：
 * 输入：s = "abc"
 * 输出：7
 * 解释：所有可能的非空子序列为 "a", "b", "c", "ab", "ac", "bc", 和 "abc" 。
 * 这些子序列中没有重复的，所以答案为 7 。
 *
 * 示例 2：
 * 输入：s = "aba"
 * 输出：6
 * 解释：所有可能的非空子序列为 "a", "b", "aa", "ab", "ba", 和 "aba" 。
 * 这些子序列中没有重复的，所以答案为 6 。
 *
 * 示例 3：
 * 输入：s = "aaa"
 * 输出：3
 * 解释：所有可能的非空子序列为 "a", "aa", 和 "aaa" 。
 * 这些子序列中没有重复的，所以答案为 3 。
 *
 * 英文：
 * Given a string s, return the number of different non-empty subsequences of s.
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * 思路：
 * 动态规划，设dp[i]表示考虑前i个字符时，不同非空子序列的数量，all表示所有子序列数量（包括空子序列），cnt数组记录以遍历的每个字符结尾的子序列数量
 */

public class DistinctSubsequencesII {
    // 时间复杂度O(n)，n是字符串s的长度
    public static int distinctSubseqII(String s) {
        int mod = 1000000007;
        char[] str = s.toCharArray();
        int[] cnt = new int[26]; // cnt[i] : 以'a'+i结尾的子序列数量
        int all = 1, newAdd; // all : 所有子序列数量，初始值为1，表示空子序列
        for (char x : str) {
            newAdd = (all - cnt[x - 'a'] + mod) % mod; // 新增的以x结尾的子序列数量
            cnt[x - 'a'] = (cnt[x - 'a'] + newAdd) % mod; // 更新以x结尾的子序列数量
            all = (all + newAdd) % mod; // 更新所有子序列数量
        }
        return (all - 1 + mod) % mod;
    }
}
