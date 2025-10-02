package slide_window;

import java.util.HashSet;
import java.util.Set;

/**
 * 给定一个字符串 s ，请你找出其中不含有重复字符的 最长子串 的长度。
 * Given a string s, find the length of the longest substring without duplicate characters.
 * <p>
 * 示例 1:
 * 输入: s = "abcabcbb"
 * 输出: 3
 * 解释: 因为无重复字符的最长子串是 "abc"，所以其长度为 3。
 * <p>
 * 示例 2:
 * 输入: s = "bbbbb"
 * 输出: 1
 * 解释: 因为无重复字符的最长子串是 "b"，所以其长度为 1。
 * 思路：滑动窗口
 * 使用一个哈希集合来存储当前窗口中的字符，使用两个指针表示窗口的左右边界。
 * 右指针不断向右移动，遇到重复字符时，左指针向右移动直到移除重复字符为止。
 * 在每一步中，更新最长子串的长度。
 *
 */

public class LengthOfLongestSubstring {
        public int lengthOfLongestSubstring(String s) {
            int n = s.length();
            Set<Character> set = new HashSet<>();
            int maxLen = 0; // 记录最长子串的长度
            int left = 0; // 滑动窗口左边界

            for (int right = 0; right < n; right++) {
                while (set.contains(s.charAt(right))) {  //右指针不断向右移动，遇到重复字符时
                    set.remove(s.charAt(left)); //左指针向右移动直到移除重复字符为止
                    left++;
                }
                set.add(s.charAt(right)); //将当前字符加入集合
                maxLen = Math.max(maxLen, right - left + 1); //更新最长子串的长度
            }

            return maxLen;
        }
}
