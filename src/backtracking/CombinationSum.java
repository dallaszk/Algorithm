package backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/**
 * 39. 组合总和问题:
 * 给定一个无重复元素的整数数组 candidates 和一个目标整数 target，
 * 找出 candidates 中所有可以使数字和为 target 的组合。
 * candidates 中的数字可以无限制重复被选取。
 * 注意：解集不能包含重复的组合。
 *
 * 示例：
 * 输入：candidates = [2,3,6,7], target = 7
 * 输出：[[2,2,3],[7]]
 *
 * 英文：
 * Given an array of distinct integers candidates and a target integer target,
 * return a list of all unique combinations of candidates where the chosen numbers sum to target.
 * The same number may be chosen from candidates an unlimited number of times.
 * All numbers (including target) are positive integers.
 *
 * 思路：使用回溯算法进行深度优先搜索，尝试所有可能的组合。
 */

public class CombinationSum {
    List<List<Integer>> res = new ArrayList<>();
    List<Integer> cur = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);                 // 便于剪枝
        dfs(candidates, 0, target);
        return res;
    }

    private void dfs(int[] candidates, int start, int remain) {
        if (remain == 0) {
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int i = start; i < candidates.length; i++) { // 从 start 开始，避免重复组合，不从0开始
            int val = candidates[i];
            if (val > remain) break;            // 剪枝
            cur.add(val);
            dfs(candidates, i, remain - val);   // 可重复选，用 i（不是 i+1）这个来保证重复选择，而不是从0开始
            cur.remove(cur.size() - 1);
        }
    }
}
