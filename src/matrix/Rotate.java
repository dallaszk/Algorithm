package matrix;

/**
 * 给定一个 n × n 的二维矩阵 matrix 表示一个图像。请你将图像顺时针旋转 90 度。
 *
 * 你必须在 原地 旋转图像，这意味着你需要直接修改输入的二维矩阵。请不要 使用另一个矩阵来旋转图像。
 *
 * 还有个方法（翻转再对角线反转）
 *
 * 英文：
 * * Given an n × n 2D matrix representing an image, rotate the image by 90 degrees clockwise.
 * * * You must rotate the image in-place, which means you need to modify the input 2D matrix directly. Do not use another matrix to rotate the image.
 * * 时间复杂度：O(n^2)，其中 n 是矩阵的边长。
 *思路：
 * 1. 先对矩阵进行转置，即将行和列交换。
 * 2. 然后再将每一行进行反转。
 * * 时间复杂度：O(n^2)，其中 n 是矩阵的边长。
 * 空间复杂度：O(1)，因为我们只使用了常数级别的额外空间来存储临时变量。
 *
 */

public class Rotate {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n / 2; i++) {
            for (int j = 0; j < (n + 1) / 2; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n - j - 1][i];
                matrix[n - j - 1][i] = matrix[n - i - 1][n - j - 1];
                matrix[n - i - 1][n - j - 1] = matrix[j][n - i - 1];
                matrix[j][n - i - 1] = temp;
            }
        }

    }
}
