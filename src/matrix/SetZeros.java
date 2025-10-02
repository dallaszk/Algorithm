package matrix;

/**
 * 给定一个 m x n 的矩阵，如果一个元素为 0，则将其所在的行和列都清零。
 * * 示例 1:
 * * 输入: matrix = [[1,1,1],[1,0,1],[1,1,1]]
 * * 输出: [[1,0,1],[0,0,0],[1,0,1]]
 * * 英文：
 * * Set Matrix Zeroes
 * * Given an m x n integer matrix matrix, if an element is 0, set its entire row and column to 0's.
 * * You must do it in place.
 * * 思路：
 * * 使用第一行和第一列作为标记，记录哪些行和列需要清零。
 * * 首先检查第一行和第一列是否需要清零，然后使用第一行和
 * * 第一列来标记其他行和列。
 * * 最后根据标记清零，注意处理第一行和第一列的特殊情况。
 * * 时间复杂度 O(m*n)，空间复杂度 O(1)。
 */

public class SetZeros {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        boolean firstRowZero = false;
        boolean firstColZero = false;

        // 1. 检查第一列是否需要清零
        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0) {
                firstColZero = true;
                break;
            }
        }

        // 2. 检查第一行是否需要清零
        for (int j = 0; j < n; j++) {
            if (matrix[0][j] == 0) {
                firstRowZero = true;
                break;
            }
        }

        // 3. 用第一行和第一列作为标记
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        // 4. 根据标记清零（跳过第一行第一列）
        for (int i = 1; i < m; i++) {
            if (matrix[i][0] == 0) {
                for (int j = 1; j < n; j++) {
                    matrix[i][j] = 0;
                }
            }
        }

        for (int j = 1; j < n; j++) {
            if (matrix[0][j] == 0) {
                for (int i = 1; i < m; i++) {
                    matrix[i][j] = 0;
                }
            }
        }

        // 5. 单独处理第一行和第一列
        if (firstRowZero) {
            for (int j = 0; j < n; j++) {
                matrix[0][j] = 0;
            }
        }

        if (firstColZero) {
            for (int i = 0; i < m; i++) {
                matrix[i][0] = 0;
            }
        }
    }
}
