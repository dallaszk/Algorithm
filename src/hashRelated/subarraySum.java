package hashRelated;

import java.util.HashMap;
import java.util.Map;

/**
 * 给定一个整数数组 nums 和一个整数 k，返回 nums 中和为 k 的子数组的个数。
 *
 * 示例 1:
 * 输入: nums = [1,1,1], k = 2
 * 输出: 2
 * 解释: 累加和为 2 的子数组有 [1,1] (索引 0 和 1) 和 [1,1] (索引 1 和 2)。
 *
 * 思路：使用前缀和和哈希表来记录前缀和出现的次数。
 * 英文：
 * Given an integer array nums and an integer k, return the number of subarrays that sum to k.
 */

public class subarraySum {
    public int subarraySum(int[] nums, int k) {
        int count = 0, pre = 0;
        Map<Integer, Integer> mp = new HashMap<>(); // 用于存储前缀和及其出现次数
        mp.put(0, 1); // 初始化前缀和为0的次数为1，表示空子数组的情况

        for (int i = 0; i < nums.length; i++) {
            pre += nums[i];
            if (mp.containsKey(pre - k)) {  // 检查当前前缀和减去 k 的值是否存在于哈希表中
                count += mp.get(pre - k); // 如果存在，说明有子数组的和为 k
            }
            mp.put(pre, mp.getOrDefault(pre, 0) + 1); // 更新当前前缀和的出现次数
        }

        return count;
    }


}
