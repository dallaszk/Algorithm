package gridCate;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * 207. 课程表
 * * 给定总课程数 numCourses 和一个数组 prerequisites，其中 prerequisites[i] = [ai, bi] 表示需要先学习课程 bi 才能学习课程 ai。
 * * 请你判断是否可能完成所有课程的学习。
 * * 英文：
 * * Given the total number of courses numCourses and an array prerequisites where prerequisites[i] = [ai, bi] means you must take course bi before course ai.
 * * Return true if you can finish all courses, otherwise return false.
 * * 思路：使用拓扑排序来判断是否存在环路。
 * * 1. 构建图的邻接表表示和入度数组。
 * * 2. 使用队列来存储入度为0的节点（可以直接学习的课程）。
 * * 3. 每次从队列中取出一个节点，将其加入结果列表，并减少其邻接节点的入度。
 * * 4. 如果某个邻接节点的入度变为0，则将其加入队列。
 * * 5. 最后检查结果列表的长度是否等于总课程数，如果是则返回true，否则返回false。
 * * 时间复杂度：O(V + E)，其中 V 是课程数，E 是先修课程的数量。
 * * 空间复杂度：O(V + E)，用于存储图的邻接表和入度数组。
 *
 *
 */

public class CanFinish {
    class CanFinish1 {
        //逆向拓扑，深度优先搜索
        List<List<Integer>> edges; // 邻接表表示图
        int[] visited; // 访问状态数组，0表示未访问，1表示正在访问，2表示已访问
        boolean valid = true; // 标记是否存在环路

        public boolean canFinish(int numCourses, int[][] prerequisites) {
            edges = new ArrayList<List<Integer>>();
            for (int i = 0; i < numCourses; i++) { // 初始化邻接表
                edges.add(new ArrayList<Integer>());
            }
            visited = new int[numCourses];
            for (int[] info : prerequisites) { // 构建图的邻接表
                edges.get(info[1]).add(info[0]);
            }

            for (int i = 0; i < numCourses && valid; i++) { // 遍历每个课程
                if (visited[i] == 0) {
                    dfs(i);
                }
            }
            return valid;
        }

        public void dfs(int u) {
            visited[u] = 1; // 标记为正在访问
            for (int v : edges.get(u)) { // 遍历邻接节点
                if (visited[v] == 0) { // 如果未访问，则继续深度优先搜索
                    dfs(v);
                    if (!valid) { // 如果在深度优先搜索中发现环路，则返回
                        return;
                    }

                } else if (visited[v] == 1) { // 如果正在访问，则说明存在环路
                    valid = false;
                    return;
                }
            }
            visited[u] = 2; // 标记为已访问
        }

    }

    class CanFinish2 {
        List<List<Integer>> edges;
        int[] indeg;

        public boolean canFinish(int numCourses, int[][] prerequisites) {
            edges = new ArrayList<List<Integer>>();
            for (int i = 0; i < numCourses; i++) {
                edges.add(new ArrayList<Integer>());
            }
            indeg = new int[numCourses];

            for (int info[] : prerequisites) { // 构建图的邻接表和入度数组
                edges.get(info[1]).add(info[0]);
                ++indeg[info[0]];
            }

            Queue<Integer> queue = new LinkedList<>();

            for (int i = 0; i < numCourses; i++) { // 将入度为0的节点加入队列
                if (indeg[i] == 0) {
                    queue.offer(i);
                }
            }

            int visited = 0;
            while (!queue.isEmpty()) {
                ++visited; // 访问一个节点
                int u = queue.poll();
                for (int v : edges.get(u)) { // 遍历邻接节点
                    --indeg[v]; // 减少入度
                    if (indeg[v] == 0) { // 如果入度变为0，则可以直接学习该课程
                        queue.offer(v);
                    }
                }
            }

            return visited == numCourses; // 如果访问的节点数等于总课程数，则返回true，否则返回false

        }
    }


}
