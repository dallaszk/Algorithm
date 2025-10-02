package gridCate;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 994. 腐烂的橘子
 * <p>
 * 给定一个 m x n 的网格 grid，其中每个单元格可以是以下三种值之一：
 * 0 表示空单元格，
 * 1 表示新鲜橘子，
 * 2 表示腐烂的橘子。
 * 每分钟，任何与腐烂橘子相邻（上下左右）的新鲜橘子都会变成腐烂的橘子。
 * 返回使所有新鲜橘子腐烂所需的最小分钟数。如果无法使所有新鲜橘子腐烂，则返回 -1。
 *
 * 英文：
 * Given an m x n grid where each cell can be one of the following three values:
 * 0 representing an empty cell,
 * 1 representing a fresh orange,
 * 2 representing a rotten orange.
 * Every minute, any fresh orange that is adjacent (up, down, left, or right) to a rotten orange will become rotten.
 * Return the minimum number of minutes that must elapse until no fresh oranges remain. If it is impossible for all fresh oranges to become rotten, return -1.
 * <p>
 * 思路：使用广度优先搜索（BFS）来模拟腐烂过程。
 * 1. 初始化队列，将所有腐烂的橘子加入队列，并统计新鲜橘子的数量。
 * 2. 每次从队列中取出一个腐烂的橘子，检查其四个方向（上下左右）的相邻单元格，如果是新鲜橘子，则将其变为腐烂，并加入队列。
 * 3. 每次处理完一层（即一分钟），增加分钟计数。
 * 4. 最后检查是否还有新鲜橘子，如果有则返回 -1，否则返回分钟计数。
 */

public class OrangesRotting {
    public int orangesRotting(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int fresh = 0; // 新鲜橘子数量

        // 1. 初始化队列（所有腐烂橘子） & 统计新鲜橘子
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    queue.offer(new int[]{i, j});
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        if (fresh == 0) return 0; // 没有新鲜橘子

        int minutes = -1;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}}; // 四个方向的移动

        // 2. BFS
        while (!queue.isEmpty()) {
            int size = queue.size();
            minutes++;
            for (int k = 0; k < size; k++) { // 每一层代表一分钟
                int[] cur = queue.poll();
                for (int[] d : dirs) {
                    int x = cur[0] + d[0], y = cur[1] + d[1]; // 计算四个方向的坐标
                    if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) { // 如果是新鲜橘子
                        grid[x][y] = 2; // 变腐烂
                        fresh--;
                        queue.offer(new int[]{x, y});
                    }
                }
            }
        }

        return fresh == 0 ? minutes : -1;
    }
}
