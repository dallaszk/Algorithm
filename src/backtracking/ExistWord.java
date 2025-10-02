package backtracking;

/**
 * 79. 单词搜索问题
 * 给定一个二维网格 board 和一个字符串 word，判断 word 是否存在于网格中。
 * 单词必须按照字母顺序连续相邻的字母构成，且每个字母只能使用一次。
 * 示例：
 * 输入：board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCCED"
 * 输出：false
 * 英文：
 * Given an m x n grid of characters board and a string word, return true if word exists in the grid.
 * The word can be constructed from letters of sequentially adjacent cells, where adjacent cells are horizontally or vertically neighboring.
 * The same letter cell may not be used more than once.
 * 思路：使用回溯法（Backtracking）来搜索单词。
 * 1. 遍历网格中的每个字符，如果该字符与单词的第一个字符匹配，则开始回溯搜索。
 * 2. 在回溯过程中，检查当前字符是否与单词的当前字符匹配，并且确保不越界或重复使用字符。
 * 3. 如果找到完整的单词，则返回 true；如果无法继续搜索，则返回 false。
 * 4. 使用一个辅助函数来进行回溯搜索，参数包括当前字符在单词中的索引、当前行和列坐标。
 * 时间复杂度：O(m * n * 4^L)，其中 m 和 n 分别是网格的行数和列数，L 是单词的长度。
 * 空间复杂度：O(m * n)，用于存储访问状态。
 */

public class ExistWord {
    public boolean exist(char[][] board, String word) {
        if (word == null || word.length() == 0)
            return true;
        if (board.length == 0)
            return false;
        char[] targrt = word.toCharArray();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == targrt[0]) {
                    if (backtracking(board, 0, targrt, i, j)) {
                        return true;
                    }
                }
            }
        }

        return false;

    }

    public boolean backtracking(char[][] board, int cur, char[] word, int row, int col) {
        // 递归出口：已经找到完整的 word
        if (cur == word.length) {
            return true;
        }

        // 越界或者字符不匹配直接剪枝
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length || board[row][col] != word[cur]) {
            return false;
        }

        // 做选择：标记已访问
        char temp = board[row][col];
        board[row][col] = '#';

        // 向四个方向递归
        boolean found = backtracking(board, cur + 1, word, row + 1, col) ||
                backtracking(board, cur + 1, word, row - 1, col) ||
                backtracking(board, cur + 1, word, row, col + 1) ||
                backtracking(board, cur + 1, word, row, col - 1);

        // 撤销选择：恢复
        board[row][col] = temp;

        return found;
    }


    //错误版本：没有标记已经访问过的字符，可能会导致重复使用同一个字符。
//    public boolean exist(char[][] board, String word) {
//        if (word == null || word.length() == 0) return true;
//        if (board.length == 0) return false;
//        char[] targrt = word.toCharArray();
//        for (int i = 0; i < board.length; i++) {
//            for (int j = 0; j < board[0].length; j++) {
//                if (board[i][j] == targrt[0]) {
//                    if (backtracking(board, 0, targrt, i, j)) {
//                        return true;
//                    }
//                }
//            }
//        }
//        return false;
//    }
//
//    public boolean backtracking(char[][] board, int cur, char[] word, int row, int col) {
//        if (cur == word.length - 1) {
//            return true;
//        }
//        if (board[row][col] == word[cur]) {
//            cur++;
//            if (row + 1 < board.length) {
//                if (backtracking(board, cur, word, row + 1, col)) return true;
//            }
//            if (row - 1 >= 0) {
//                if (backtracking(board, cur, word, row - 1, col)) return true;
//            }
//            if (col + 1 < board[0].length) {
//                if (backtracking(board, cur, word, row, col + 1)) return true;
//            }
//            if (col - 1 >= 0) {
//                if (backtracking(board, cur, word, row, col - 1)) return true;
//            }
//        }
//        return false;
//    }


}
