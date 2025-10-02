package queueRelated;

import java.util.*;

/**
 * 给定一个整数数组 nums 和一个滑动窗口的大小 k，请你找出所有滑动窗口中的最大值。
 * * 示例 1:
 * * 输入: nums = [1,3,-1,-3,5,3,6,7], k = 3
 * * 输出: [3,3,5,5,6,7]
 * * 思路：使用优先队列（最大堆）或单调队列来维护滑动窗口内的最大值。
 * * 优先队列：每次将新元素加入堆中，并移除已经滑出窗口的元素，堆顶即为当前窗口的最大值。
 * * 单调队列：使用双端队列维护一个严格单调递减的队列，队首即为当前窗口的最大值。
 *
 * 英文：
 * Given an integer array nums and a sliding window size k, find the maximum value in each sliding window.
 */


public class MaxSlidingWindow {
    //优先队列
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>((int[] pair1, int[] pair2) -> pair1[0] != pair2[0]
                ? pair2[0] - pair1[0]   // 按值从大到小
                : pair2[1] - pair1[1]); // 值相同则按索引从大到小
        for (int i = 0; i < k; i++) {
            pq.offer(new int[]{nums[i], i});
        }

        int[] ans = new int[n - k + 1];
        assert pq.peek() != null;
        ans[0] = pq.peek()[0];

        for (int i = k; i < n; i++) {
            pq.offer(new int[]{nums[i], i});
            while (true) {
                assert pq.peek() != null;
                if (!(pq.peek()[1] <= i - k)) break; // 清除已经滑出窗口左边界的堆顶元素
                pq.poll();
            }
            ans[i - k + 1] = pq.peek()[0]; // 当前窗口最大值
        }

        return ans;
    }

    //单调队列
    public int[] maxSlidingWindow2(int[] nums, int k) {
        int n = nums.length;
        Deque<Integer> deque = new LinkedList<>();
        for (int i = 0; i < k; i++) { //保证一个双端队列严格单调递减，即移除i<j,nums[i]<nums[j]的情况
            while (!deque.isEmpty() && nums[i] >= nums[deque.peekLast()]) {
                deque.pollLast();
            }
            deque.offerLast(i);
        }
        int[] ans = new int[n - k + 1];
        ans[0] = nums[deque.peekFirst()];
        for (int i = k; i < n; i++) {
            while (!deque.isEmpty() && nums[i] > nums[deque.peekLast()]) { //保证一个双端队列严格单调递减，即移除i<j,nums[i]<nums[j]的情况
                deque.pollLast();
            }
            deque.offerLast(i);
            while (deque.peekFirst() <= i - k) {  //如果最大的不在滑动窗口内，移除
                deque.pollFirst();
            }
            ans[i - k + 1] = nums[deque.peekFirst()]; //加入，不需要移出因为有可能下一次还在窗口内
        }

        return ans;

    }


}
