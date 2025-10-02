package heap;

import java.util.*;

/**
 * 给定一个整数数组 nums 和一个整数 k，请返回数组中出现频率前 k 高的元素。
 * 示例 1:
 * 输入: nums = [1,1,1,2,2,3], k = 2
 * 输出: [1,2]
 * 思路：使用 HashMap 存储每个数字及其出现的频率，然后使用最大堆来找出前 k 个频率最高的元素。
 *
 * 英文：
 * Given an integer array nums and an integer k, return the k most frequent elements.
 *
 */

public class TopKFrequent {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>(); // 使用 HashMap 存储每个数字及其出现的频率
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<int[]> list = new ArrayList<>();

        map.forEach((key, value) -> {list.add(new int[] { value, key });}); // 将频率和数字存入列表

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]); // 创建最大堆，按频率从大到小排序
        maxHeap.addAll(list); // 将列表中的元素添加到最大堆中

        int[] ans = new int[k];

        for (int i = 0; i < k; i++) { // 从最大堆中取出前 k 个元素
            ans[i] = Objects.requireNonNull(maxHeap.poll())[1];
        }

        return ans;

    }
}
