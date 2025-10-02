package backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 78. 子集问题
 * 给定一个整数数组 nums，返回该数组所有可能的子集（幂集）。
 * 解集不能包含重复的子集。
 * 示例：
 * 输入：nums = [1,2,3]
 * 输出：[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
 * 英文：
 * Given an integer array nums, return all possible subsets (the power set).
 * The solution set must not contain duplicate subsets.
 * <p>
 * 思路：使用回溯算法生成所有可能的子集。
 */

public class Subsets {
    List<List<Integer>> res = new ArrayList<>();
    List<Integer> cur = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        backtracking(nums, 0);
        return res;

    }

    public void backtracking(int[] nums, int index) {
        res.add(new ArrayList<>(cur)); // 将当前子集添加到结果中

        for (int i = index; i < nums.length; i++) { // 从当前索引开始，避免重复子集
            cur.add(nums[i]);
            backtracking(nums, i + 1); // 递归调用，继续添加下一个元素
            cur.remove(cur.size() - 1); // 回溯，移除最后一个元素以尝试其他组合
        }

    }
}
