package hashRelated;

import java.util.HashMap;

/**
 * 和为 K 的子数组
 * 给你一个整数数组 nums 和一个整数 k ，请你统计并返回 该数组中和为 k 的子数组的个数 。
 * 子数组是数组中元素的连续非空序列。
 */
public class SumKSub {
}

class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0, prefixSum = 0;
        HashMap<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1); // 处理前缀和刚好等于 k 的情况

        for (int num : nums) {
            prefixSum += num; // 更新前缀和
            if (prefixCount.containsKey(prefixSum - k)) {
                count += prefixCount.get(prefixSum - k); // 找到符合条件的子数组
            }
            prefixCount.put(prefixSum, prefixCount.getOrDefault(prefixSum, 0) + 1); // 更新前缀和出现次数
        }
        return count;
    }
}
