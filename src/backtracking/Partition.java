package backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Partition {
    //1.回溯+分治
//    public List<List<String>> partition(String s) {
//        List<List<String>> res = new ArrayList<>();
//        backtracking(s, 0, new ArrayList<>(), res);
//        return res;
//
//    }
//
//    public void backtracking(String s, int index, List<String> cur, List<List<String>> res) {
//        if (index == s.length()) {
//            res.add(new ArrayList<>(cur));
//            return;
//        }
//
//        for (int i = index; i < s.length(); i++) {
//            String sub = s.substring(index, i + 1); // 获取当前子串
//            if (isPalindrome(sub)) { // 检查子串是否为回文，如果不是回文则跳过
//                cur.add(sub); // 将子串添加到当前路径
//                backtracking(s, i + 1, cur, res); // 递归调用，继续处理下一个子串
//                cur.remove(cur.size() - 1); // 回溯，移除最后一个子串以尝试其他组合
//            }
//        }
//    }
//
//    public boolean isPalindrome(String s) { // 检查字符串是否为回文
//        int left = 0, right = s.length() - 1;
//        while (left < right) {
//            if (s.charAt(left) != s.charAt(right)) {
//                return false;
//            }
//            left++;
//            right--;
//        }
//        return true;
//    }

    //2.回溯+动态规划

    int[][] f;
    List<List<String>> ret = new ArrayList<List<String>>();
    List<String> ans = new ArrayList<String>();
    int n;

    public List<List<String>> partition(String s) {
        n = s.length();
        f = new int[n][n];

        dfs(s, 0);
        return ret;
    }

    public void dfs(String s, int i) {
        if (i == n) {
            ret.add(new ArrayList<String>(ans));
            return;
        }
        for (int j = i; j < n; ++j) {
            if (isPalindrome(s, i, j) == 1) { // 如果子串 s[i..j] 是回文串
                ans.add(s.substring(i, j + 1)); // 将子串添加到答案中
                dfs(s, j + 1); // 递归调用，继续处理下一个子串
                ans.remove(ans.size() - 1); // 回溯，移除最后一个子串以尝试其他组合
            }
        }
    }

    // 记忆化搜索中，f[i][j] = 0 表示未搜索，1 表示是回文串，-1 表示不是回文串
    public int isPalindrome(String s, int i, int j) {
        if (f[i][j] != 0) { // 如果已经计算过，直接返回结果
            return f[i][j];
        }
        if (i >= j) { // 如果 i >= j，说明子串长度为 0 或 1，都是回文
            f[i][j] = 1;
        } else if (s.charAt(i) == s.charAt(j)) {
            f[i][j] = isPalindrome(s, i + 1, j - 1); // 递归检查子串是否为回文
        } else {
            f[i][j] = -1; // 如果首尾字符不相等，则不是回文串
        }
        return f[i][j]; // 返回结果
    }


}
