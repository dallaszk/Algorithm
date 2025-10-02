package heap;

import java.util.PriorityQueue;

/**
 * 设计一个支持以下两种操作的数据结构：
 * 1. 添加一个整数到数据结构中。
 * 2. 返回数据结构中的中位数。
 *
 * 思路：使用两个堆来维护数据结构，一个最大堆（maxHeap）存储较小的一半元素，另一个最小堆（minHeap）存储较大的一半元素。
 * 当添加新元素时，根据其值将其放入相应的堆中，并确保两个堆的大小差不超过1。
 * 中位数可以通过查看两个堆的顶端元素来计算。
 *
 * 英文：
 * Design a data structure that supports adding integers and finding the median of all elements added so far.
 */

class MedianFinder {
    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;


    public MedianFinder() {
        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>((a, b) -> b - a);

    }

    public void addNum(int num) {
        if (minHeap.isEmpty() || num > minHeap.peek()) {
            minHeap.offer(num);
        } else {
            maxHeap.offer(num);
        }

        if (minHeap.size() > maxHeap.size() + 1) {
            maxHeap.offer(minHeap.poll());
        } else if (maxHeap.size() > minHeap.size()) {
            minHeap.offer(maxHeap.poll());
        }

    }

    public double findMedian() {
        if (minHeap.size() == maxHeap.size()) {
            return (minHeap.peek() + maxHeap.peek()) / 2.0;
        } else {
            return minHeap.peek();
        }

    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */