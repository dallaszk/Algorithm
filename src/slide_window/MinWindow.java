package slide_window;

import java.util.HashMap;
import java.util.Map;

/**
 * 最小覆盖子串
 * 给你一个字符串 s、一个字符串 t，返回 s 中覆盖 t 所有字符的最小子串。
 * * 如果 s 中不存在覆盖 t 所有字符的子串，则返回空字符串 ""。
 * <p>
 * * 示例 1:
 * * 输入: s = "ADOBECODEBANC", t = "ABC"
 * * * 输出: "BANC"
 * <p>
 * 英文：
 * * Minimum Window Substring
 * * Given two strings s and t, return the minimum window in s that contains all characters in t (including duplicates).
 * <p>
 * 思路：
 * 右窗口不断移动，直到包含 t 中所有字符，然后左窗口收缩，直到不再包含 t 中所有字符。
 */


public class MinWindow {
    public String minWindow(String s, String t) {
        if (s == null || s.isEmpty() || t == null || t.isEmpty() || s.length() < t.length()) return "";

        Map<Character, Integer> need = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();

        // 初始化 need，记录 t 中每个字符的出现次数
        for (char c : t.toCharArray()) need.put(c, need.getOrDefault(c, 0) + 1);

        int left = 0, right = 0; // 窗口的左右边界
        int valid = 0; // 已经匹配上的字符数量
        int start = 0, minLen = Integer.MAX_VALUE; // 最小窗口的起始位置和长度

        while (right < s.length()) {
            char r = s.charAt(right);
            right++; // 右窗口不断扩大

            // 更新窗口内字符的计数
            if (need.containsKey(r)) {
                window.put(r, window.getOrDefault(r, 0) + 1);
                if (window.get(r).equals(need.get(r))) valid++;
            }

            // 当窗口内的字符已经完全包含了 t 中的所有字符时
            while (valid == need.size()) {
                // 更新最小窗口的起始位置和长度
                if (right - left < minLen) {
                    start = left;
                    minLen = right - left;
                }

                char l = s.charAt(left);
                // 缩小窗口，移动左边界
                if (need.containsKey(l)) {
                    window.put(l, window.get(l) - 1);
                    if (window.get(l) < need.get(l)) valid--;
                }
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}
