package gridCate;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 200. 岛屿数量
 * <p>
 * 给定一个由 '1'（陆地）和 '0'（水）组成的二维网格，计算岛屿的数量。
 * 一个岛屿是由四个方向（上下左右）连接的 '1' 组成的区域。你可以假设网格的四个边缘都被水包围。
 * <p>
 * 英文：
 * Given a 2D grid of '1's (land) and '0's (water), count the number of islands.
 * An island is surrounded by water and is formed by connecting adjacent lands horizontally or vertically.
 * You may assume all four edges of the grid are all surrounded by water.
 * <p>
 * 思路：使用广度优先搜索（BFS）或深度优先搜索（DFS）来遍历每个岛屿。
 * 1. 遍历网格，如果遇到 '1'，则表示找到一个新的岛屿，计数加一，并将该位置标记为 '0'（水）。
 * 2. 使用 BFS 或 DFS 来遍历该岛屿，将所有相连的 '1' 都标记为 '0'。
 * 3. 重复以上步骤直到遍历完整个网格。
 */

public class NumIslands {
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int nr = grid.length;
        int nc = grid[0].length;
        int num_islands = 0;

        for (int r = 0; r < nr; ++r) {
            for (int c = 0; c < nc; ++c) {
                if (grid[r][c] == '1') { // 找到一个新的岛屿
                    ++num_islands;
                    grid[r][c] = '0';
                    Queue<Integer> neighbors = new LinkedList<>();
                    neighbors.add(r * nc + c); // 将当前坐标转换为一维索引
                    while (!neighbors.isEmpty()) {
                        int id = neighbors.remove(); // 取出一维索引
                        int row = id / nc; // 计算行索引
                        int col = id % nc; // 计算列索引
                        if (row - 1 >= 0 && grid[row - 1][col] == '1') { // 检查上方
                            neighbors.add((row - 1) * nc + col);
                            grid[row - 1][col] = '0';
                        }
                        if (row + 1 < nr && grid[row + 1][col] == '1') { // 检查下方
                            neighbors.add((row + 1) * nc + col);
                            grid[row + 1][col] = '0';
                        }
                        if (col - 1 >= 0 && grid[row][col - 1] == '1') { // 检查左方
                            neighbors.add(row * nc + col - 1);
                            grid[row][col - 1] = '0';
                        }
                        if (col + 1 < nc && grid[row][col + 1] == '1') {// 检查右方
                            neighbors.add(row * nc + col + 1);
                            grid[row][col + 1] = '0';
                        }
                    }
                }
            }
        }

        return num_islands;


    }

}
