package dynamicProgramming;

/**
 * 467.环绕字符串中唯一的子字符串
 * 把字符串 s 看作是 "abcdefghijklmnopqrstuvwxyz" 的无限环绕字符串，所以 s 看起来是这样的："...zabcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyzabcd...." 。
 * 现在我们有了一个有限的字符串 p 。请你统计并返回 p 在 s 中作为 子串 出现的 不同 非空子串的数目。
 *
 * 示例 1：
 * 输入：p = "a"
 * 输出：1
 * 解释：字符串 s 中只有一个"a"子字符。
 *
 * 示例 2：
 * 输入：p = "cac"
 * 输出：2
 * 解释：字符串 s 中的字符串“cac”只有两个子串“a”、“c”。注意“c”只计数一次。
 *
 * 示例 3：
 * 输入：p = "zab"
 * 输出：6
 * 解释：在字符串 s 中有六个子串“z”、“a”、“b”、“za”、“ab”、“zab”。
 *
 * 英文：
 * Consider the string s to be the infinite wraparound string of "abcdefghijklmnopqrstuvwxyz",
 * so s will look like this: "...zabcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyzabcd....".
 * Now we have another string p. Your job is to find out how many unique non-empty substrings of p are present in s.
 *
 * 思路：
 * 动态规划，dp[i] : p中必须以'a'的子串，最大延伸长度是多少，延伸一定要跟据base串的规则
 */

public class UniqueSubstringsWraparoundString {
    // 时间复杂度O(n)，n是字符串s的长度，字符串base长度为正无穷
    public static int findSubstringInWraproundString(String str) {
        int n = str.length();
        int[] s = new int[n];
        // abcde...z -> 0, 1, 2, 3, 4....25
        for (int i = 0; i < n; i++) {
            s[i] = str.charAt(i) - 'a';
        }
        // dp[0] : s中必须以'a'的子串，最大延伸长度是多少，延伸一定要跟据base串的规则
        int[] dp = new int[26];
        // s : c d e....
        //     2 3 4
        dp[s[0]] = 1;
        for (int i = 1, cur, pre, len = 1; i < n; i++) {
            cur = s[i];
            pre = s[i - 1];
            // pre cur
            if ((pre == 25 && cur == 0) || pre + 1 == cur) {
                // (前一个字符是'z' && 当前字符是'a') || 前一个字符比当前字符的ascii码少1
                len++;
            } else {
                len = 1;
            }
            dp[cur] = Math.max(dp[cur], len);
        }
        int ans = 0;
        for (int i = 0; i < 26; i++) {
            ans += dp[i];
        }
        return ans;
    }
}
