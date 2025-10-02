package backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 46.全排列问题:
 * 画递归树，套用公式
 *
 */

public class Permutation {

}

class Solution {

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<List<Integer>>();
        backtrack(new ArrayList<>(nums.length), nums, res, new boolean[nums.length]);
        return res;
    }

    public void backtrack(List<Integer> path, int[] nums, List<List<Integer>> result, boolean[] used) {
        if (path.size() == nums.length) { // 递归终止条件
            result.add(new ArrayList<>(path)); // 注意这里要new一个新的list
            return;
        }

        for (int i = 0; i < nums.length; i++) { // 递归的选择列表
            if (used[i]) {
                continue;
            }
            used[i] = true;
            path.add(nums[i]);
            backtrack(path, nums, result, used);
            // 回溯
            used[i] = false;
            path.remove(path.size() - 1); // remove删除的是索引对应的值，不是值
        }
    }

}
