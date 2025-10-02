package matrix;

import java.util.ArrayList;
import java.util.List;

/**
 * 螺旋遍历：从左上角开始，按照 向右、向下、向左、向上 的顺序 依次 提取元素，然后再进入内部一层重复相同的步骤，直到提取完所有元素。
 *
 * 英文：
 * Spiral Order: Starting from the top-left corner, extract elements in the order of right, down, left, and up, then repeat the same steps for the inner layer until all elements are extracted.
 *
 * * 时间复杂度：O(m * n)，其中 m 是矩阵的行数，n 是矩阵的列数。
 */

public class SpiralOrder {
    public List<Integer> spiralOrder(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return null;
        }
        int rows = matrix.length, columns = matrix[0].length;
        List<Integer> order = new ArrayList<Integer>(columns * rows);
        int left = 0, right = columns - 1, top = 0, bottom = rows - 1; // 初始化边界变量
        while (left <= right && top <= bottom) {  // 当左边界小于等于右边界且上边界小于等于下边界时，继续遍历
            for (int column = left; column <= right; column++) {
                // 向右遍历
                order.add(matrix[top][column]);
            }
            for (int row = top + 1; row <= bottom; row++) {
                // 向下遍历
                order.add(matrix[row][right]);
            }
            if (left < right && top < bottom) { // 确保还有内部层级需要遍历
                for (int column = right - 1; column > left; column--) {
                    // 向左遍历
                    order.add(matrix[bottom][column]);
                }
                for (int row = bottom; row > top; row--) {
                    // 向上遍历
                    order.add(matrix[row][left]);
                }
            }
            left++;
            right--;
            top++;
            bottom--;
        }
        return order;

    }
}
