package stack;

import java.util.Stack;

/**
 * 394. 字符串解码
 * 给定一个经过编码的字符串，返回它解码后的字符串。
 * 编码规则为：k[encoded_string]，表示重复 encoded_string k 次。
 * 注意：k 是正整数。
 *
 * 英文：
 * Given an encoded string, return its decoded string.
 * The encoding rule is: k[encoded_string], where the encoded_string inside the square brackets is being repeated exactly k times.
 * Note: k is a positive integer.
 *
 * 思路：
 * 使用两个栈，一个存储数字，一个存储字符串。遍历字符串时，遇到数字时累积数字，遇到左括号时将当前字符串入栈并清空，遇到右括号时弹出数字和字符串进行拼接。
 *
 * 时间复杂度：O(n)，其中 n 是字符串的长度。
 * 空间复杂度：O(n)，在最坏情况下，栈中可能存储所有字符。
 */

public class DecodeString {
    public String decodeString(String s) {
        Stack<Integer> numStack = new Stack<>();   // 数字栈
        Stack<String> strStack = new Stack<>();    // 字符串栈
        StringBuilder str = new StringBuilder();   // 当前累积的字符串

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) { // 遇到数字
                int n = c - '0';
                while (i + 1 < s.length() && Character.isDigit(s.charAt(i + 1))) {
                    n = 10 * n + (s.charAt(++i) - '0');
                }
                numStack.push(n); // 入数字栈
            }
            else if (c == '[') { // 遇到左括号
                strStack.push(str.toString()); // 当前字符串入栈
                str.setLength(0); // 清空，开始记录新段
            }
            else if (c == ']') { // 遇到右括号
                int repeatTimes = numStack.pop();
                StringBuilder tmp = new StringBuilder();
                for (int j = 0; j < repeatTimes; j++) {
                    tmp.append(str);
                }
                str = new StringBuilder(strStack.pop() + tmp);
            }
            else { // 普通字符
                str.append(c);
            }
        }

        return str.toString();
    }
}
