package binarySearch;

/**
 * 74. 搜索二维矩阵
 * 编写一个高效的算法来判断一个 m x n 的矩阵中，是否存在一个目标值。
 * 该矩阵具有以下特性：每行中的整数从左到右按升序排列，每行的第一个整数大于前一行的最后一个整数。
 * 示例：输入：matrix = [[1,3,5],[7,9,11],[13,15,17]], target = 9 输出：true
 * 英文：Write an efficient algorithm that searches for a value in an m x n matrix. This matrix has the following properties: Integers in each row are sorted from left to right, and the first integer of each row is greater than the last integer of the previous row.
 * <p>
 * 思路：将二维矩阵视为一维数组，使用二分查找来寻找目标值。
 * 时间复杂度：O(log(m*n))，空间复杂度：O(1)。
 **/

public class SearchMatrix {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length, col = matrix[0].length;
        int low = 0, high = row * col - 1; // 将二维矩阵视为一维数组

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int num = matrix[mid / col][mid % col]; // 计算 mid 对应的二维矩阵位置
            if (num < target) {
                low = mid + 1;
            } else if (num > target) {
                high = mid - 1;
            } else {
                return true;
            }
        }
        return false;
    }
}
