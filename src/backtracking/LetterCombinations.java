package backtracking;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LetterCombinations {
    private static final Map<Character, String> MAP = new HashMap<>();
    static {
        MAP.put('2', "abc");
        MAP.put('3', "def");
        MAP.put('4', "ghi");
        MAP.put('5', "jkl");
        MAP.put('6', "mno");
        MAP.put('7', "pqrs");  // 4 个
        MAP.put('8', "tuv");
        MAP.put('9', "wxyz");  // 4 个
    }

    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.isEmpty()) return res;

        StringBuilder path = new StringBuilder(); // 用 StringBuilder 代替 String，减少字符串拼接的开销
        backtrack(digits, 0, path, res);
        return res;
    }

    private void backtrack(String digits, int idx, StringBuilder path, List<String> res) {
        if (idx == digits.length()) {
            res.add(path.toString());
            return;
        }
        String letters = MAP.get(digits.charAt(idx));
        if (letters == null) return; // 非 2-9 直接跳过或抛错也行

        for (int i = 0; i < letters.length(); i++) {
            path.append(letters.charAt(i)); // 选择
            backtrack(digits, idx + 1, path, res); // 递归
            path.deleteCharAt(path.length() - 1); // 回溯
        }
    }
}
