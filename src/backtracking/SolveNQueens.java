package backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 51. N 皇后问题
 * 给定一个整数 n，返回所有不同的 n 皇后问题的解决方案。
 * 每个解决方案包含一个不同的 n x n 二维棋盘，棋盘上有 'Q' 表示皇后，'.' 表示空位。
 * 示例：输入：n = 4 输出：[[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
 * 英文：Given an integer n, return all distinct solutions to the n-queens puzzle.
 * Each solution contains a distinct board configuration of the n-queens' placement, where 'Q' and '.' both indicate a queen and an empty space, respectively.
 *
 * 思路：使用回溯算法尝试在每一行放置皇后，并检查是否满足不同行、列和对角线的约束条件。
 * 时间复杂度：O(n!)，空间复杂度：O(n^2)。
 */

public class SolveNQueens {
    List<List<String>> res = new ArrayList<>();
    char[][] board;

    public List<List<String>> solveNQueens(int n) {
        board = new char[n][n];
        // 初始化棋盘为 '.'
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }
        backtrack(n, 0);
        return res;
    }

    private void backtrack(int n, int row) {
        if (row == n) { // 所有皇后都已放置完毕
            // 转换棋盘为字符串列表
            List<String> path = new ArrayList<>();
            for (int i = 0; i < n; i++) { // 将每一行转换为字符串
                path.add(new String(board[i]));
            }
            res.add(path); // 添加到结果列表中
            return;
        }

        for (int col = 0; col < n; col++) {
            if (isValid(n, row, col)) { // 检查是否可以在 (row, col) 放置皇后
                board[row][col] = 'Q'; // 放置皇后
                backtrack(n, row + 1); // 递归到下一行
                board[row][col] = '.'; // 回溯
            }
        }
    }

    private boolean isValid(int n, int row, int col) {
        // 检查列
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') return false;
        }
        // 检查左上对角线
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') return false;
        }
        // 检查右上对角线
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (board[i][j] == 'Q') return false;
        }
        return true;
    }
}
