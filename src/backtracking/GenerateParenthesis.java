package backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 22. 括号生成问题
 * 给定一个整数 n，生成所有可能的有效括号组合。
 * 示例：输入：n = 3 输出：["((()))","(()())","(())()","()(())","()()()"]
 * 英文：Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.
 *
 * 思路：使用回溯算法生成所有可能的括号组合，确保每次添加括号时都保持有效性。
 * 确保左括号的数量不超过 n，右括号的数量不超过左括号的数量。
 * 时间复杂度：O(4^n / sqrt(n))，空间复杂度：O(n)。
 *
 */

public class GenerateParenthesis {
//    public List<String> generateParenthesis(int n) {
//        List<String> res = new ArrayList<>();
//        StringBuilder cur = new StringBuilder();
//        if (n == 0) return res;
//        backtracking(res, cur, n, n);
//        return res;
//
//    }
//
//    public void backtracking(List<String> res, StringBuilder cur, int leftNum, int rightNum) {
//        if (leftNum == 0 && rightNum == 0) {
//            // cur = new StringBuilder();
//            res.add(cur.toString());
//            return;
//        }
//
//        for (int i = 0; i < 2; i++) {
//            if (i == 0 && leftNum != 0) {
//                cur.append('(');
//                leftNum--;
//                backtracking(res, cur, leftNum, rightNum);
//                cur.deleteCharAt(cur.length() - 1);
//                leftNum++;
//            } else if (i == 1 && rightNum != 0 && rightNum - leftNum > 0) {
//                cur.append(')');
//                rightNum--;
//                backtracking(res, cur, leftNum, rightNum);
//                cur.deleteCharAt(cur.length() - 1);
//                rightNum++;
//            }
//
//
//        }
//
//
//    }

    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        backtracking(res, new StringBuilder(), n, n);
        return res;
    }

    public void backtracking(List<String> res, StringBuilder cur, int left, int right) {
        if (left == 0 && right == 0) { // 递归终止条件：当左右括号都用完时
            res.add(cur.toString());
            return;
        }

        if (left > 0) { // 保证左括号数大于0时才能加 '('
            cur.append('(');
            backtracking(res, cur, left - 1, right);
            cur.deleteCharAt(cur.length() - 1);
        }

        if (right > left) {  // 保证右括号数大于左括号时才能加 ')'
            cur.append(')');
            backtracking(res, cur, left, right - 1);
            cur.deleteCharAt(cur.length() - 1);
        }
    }

}
