package hashRelated;

import java.util.HashSet;
import java.util.Set;

/**
 * 给定一个未排序的整数数组 nums ，返回最长连续序列的长度。
 * 要求算法的时间复杂度为 O(n)。
 *
 * Given an unsorted array of integers nums, return the length of the longest consecutive(连续) elements sequence.
 *
 * You must write an algorithm that runs in O(n) time.
 *
 * 思路：
 * 1. 使用哈希表存储所有数字，方便快速查找。
 * 2. 遍历每个数字，如果它的前一个数字不存在，则从这个数字开始向后查找连续的数字，计算连续长度。
 * 3. 更新最长连续长度。
 */

public class LongestConsecutive {
    public int longestConsecutive(int[] nums) {
        Set<Integer> num_set = new HashSet<>();
        for (int num : nums) {
            num_set.add(num);
        }

        int longestStreak = 0;
        for (int num : num_set) {
            if (!num_set.contains(num - 1)) { //用哈希表查找这个数前面一个数是否存在，即num-1在序列中是否存在。存在那这个数肯定不是开头，直接跳过。
                int currentNum = num;
                int currentStreak = 1;

                while (num_set.contains(currentNum + 1)) { //从这个数开始，查找后面连续的数
                    currentNum++; //下一个数
                    currentStreak++; //连续长度加1
                }

                longestStreak = Math.max(longestStreak, currentStreak); //更新最长连续长度
            }
        }

        return longestStreak;
    }

}
