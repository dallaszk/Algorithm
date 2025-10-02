package stack;

import java.util.Stack;
/**
 * 20. 有效的括号
 * 给定一个只包括 '('，')'，'{'，'}'，'['，']' 的字符串 s ，判断字符串是否有效。
 *
 * 有效字符串需满足：
 * 1. 左括号必须用相同类型的右括号闭合。
 * 2. 左括号必须以正确的顺序闭合。
 *
 * 英文：
 * Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.
 *
 * An input string is valid if:
 * 1. Open brackets must be closed by the same type of brackets.
 * 2. Open brackets must be closed in the correct order.
 *
 * 思路：
 * 使用栈来匹配括号。遍历字符串时，遇到左括号就入栈，遇到右括号就检查栈顶是否是对应的左括号，如果是则出栈，否则字符串无效。
 * 最后如果栈为空，则字符串有效，否则无效。
 *
 * 时间复杂度：O(n)，其中 n 是字符串的长度。每个字符最多被压入和弹出栈一次。
 * 空间复杂度：O(n)，在最坏情况下，栈中可能存储所有的左括号。
 */



public class IsValid {
    public boolean isValid(String s) {
        if (s == null || s.length() == 0)
            return true;
        if (s.length() % 2 == 1)
            return false;

        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (!stack.isEmpty() && (c == ')' || c == ']' || c == '}')) {
                char top = stack.peek();
                if ((top == '(' && c == ')') ||
                        (top == '[' && c == ']') ||
                        (top == '{' && c == '}')) {
                    stack.pop();
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        return stack.isEmpty();
    }

}
