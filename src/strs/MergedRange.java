package strs;

import java.util.Arrays;
import java.util.LinkedList;

/**
 * 以数组 intervals 表示若干个区间的集合(无序)，其中单个区间为 intervals[i] = [starti, endi] 。请你合并所有重叠的区间，并返回 一个不重叠的区间数组，该数组需恰好覆盖输入中的所有区间 。
 * 英文：
 * * Merge Intervals
 * * Given an array of intervals where intervals[i] = [starti, endi], merge all overlapping intervals and return a new array of non-overlapping intervals that cover all the intervals in the input.
 */

public class MergedRange {
    public int[][] merge(int[][] intervals) {
        // 按照起始位置排序区间
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // 使用链表来存储合并后的区间
        LinkedList<int[]> merged = new LinkedList<>();

        // 遍历所有区间
        for (int[] interval : intervals) {
            // 如果 merged 为空或当前区间和 merged 的最后一个区间不重叠，直接添加
            if (merged.isEmpty() || merged.getLast()[1] < interval[0]) {
                merged.add(interval);
            } else {
                // 否则，合并区间，更新 merged 的最后一个区间的结束位置
                merged.getLast()[1] = Math.max(merged.getLast()[1], interval[1]);
            }
        }

        // 将链表转换为二维数组
        return merged.toArray(new int[merged.size()][]);
    }

}
