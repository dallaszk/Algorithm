package dynamicProgramming;

import java.util.ArrayList;
import java.util.List;

/**
 * 118. 杨辉三角
 * 给定一个非负整数 numRows，生成杨辉三角的前 numRows 行。
 * 在杨辉三角中，每个数是它左上方和右上方的数的和。
 * 示例：输入：numRows = 5 输出：[[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
 * 英文：Given a non-negative integer numRows, generate the first numRows of Pascal's triangle.
 *
 * 思路：使用动态规划的方法生成杨辉三角。每一行的第一个和最后一个元素为1，其余元素为上一行相邻两个元素之和。
 * 时间复杂度：O(numRows^2)，空间复杂度：O(numRows^2)。
 *
 */

public class Generate {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>(numRows);
        boolean add = ans.add(new ArrayList<>(List.of(1)));// 第一行
        for (int i = 1; i < numRows; i++) {
            List<Integer> cur = new ArrayList<>(i + 1);
            for (int j = 0; j < i + 1; j++) {
                if (j == 0 || j == i) {
                    cur.add(1);
                } else {
                    cur.add(ans.get(i - 1).get(j - 1) + ans.get(i - 1).get(j));
                }
            }
            ans.add(cur);
        }
        return ans;
    }


}


