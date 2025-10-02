package strs;

import java.util.Stack;

public class IsValidKuohao {
    public boolean isValid(String s) {
        if (s.length() % 2 == 1) {
            return false;
        }

        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '[' || ch == '{' || ch == '(') {
                stack.push(ch);
            } else if (ch == ']' || ch == '}' || ch == ')') {
                if (stack.isEmpty()) {
                    return false;
                }
                Character top = stack.pop();
                if (top == '[' && ch != ']' || top == '(' && ch != ')' || top == '{' && ch != '}')
                    return false;

            }
        }
        return stack.isEmpty();
    }
}
