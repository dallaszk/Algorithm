package slide_window;

import java.util.*;

/**
 *给定两个字符串 s 和 p，找到 s 中所有 p 的 异位词 的子串，返回这些子串的起始索引。不考虑答案输出的顺序。
 *Given two strings s and p, return an array of all the start indices of p's anagrams in s. You may return the answer in any order.
 *
 *
 * 示例 1:
 *
 * 输入: s = "cbaebabacd", p = "abc"
 * 输出: [0,6]
 * 解释:
 * 起始索引等于 0 的子串是 "cba", 它是 "abc" 的异位词。
 * 起始索引等于 6 的子串是 "bac", 它是 "abc" 的异位词。
 *
 *
 * 思路：计数+滑动窗口
 * 右窗口前进一个字符，左窗口移除一个字符，比较两个计数数组是否相等。
 */

public class FindAnagrams {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        int lenS = s.length(), lenP = p.length();
        if (lenS < lenP) return res; // s长度不足，不可能有异位词

        int[] countS = new int[26]; // 用于记录窗口内字母频率
        int[] countP = new int[26]; // 用于记录目标字符串 p 的字母频率

        // 初始化两个频率数组：分别记录 p 和 s 中前 lenP 个字符
        for (int i = 0; i < lenP; i++) {
            countP[p.charAt(i) - 'a']++;
            countS[s.charAt(i) - 'a']++;
        }

        // 比较初始化窗口是否为异位词
        if (Arrays.equals(countP, countS)) res.add(0);

        // 滑动窗口：每次向右滑动一位
        for (int i = lenP; i < lenS; i++) {
            // 加入新字符
            countS[s.charAt(i) - 'a']++;
            // 移除最左边的旧字符
            countS[s.charAt(i - lenP) - 'a']--;
            // 判断当前窗口是否为异位词
            if (Arrays.equals(countP, countS)) {
                res.add(i - lenP + 1); // 记录起始索引
            }
        }

        return res;
    }
}
