package stack;

import java.util.Deque;
import java.util.LinkedList;

/**
 * 155. 最小栈
 * 设计一个支持 push、pop、top 操作，并能在常数时间内检索到最小元素的栈。
 *
 * push(x) -- 将元素 x 推入栈中。
 * pop() -- 删除栈顶的元素。
 * top() -- 获取栈顶元素。
 * getMin() -- 检索栈中的最小元素。
 *
 * 英文：
 * Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.
 *
 * 思路：
 * 使用两个栈，一个存储所有元素，另一个存储当前最小值。每次 push 时，将新元素和当前最小值比较，更新最小值栈。
 *
 * 时间复杂度：O(1) 对于所有操作。
 * 空间复杂度：O(n)，其中 n 是栈中元素的数量。
 */

public class MinStack {
    Deque<Integer> xStack;
    Deque<Integer> minStack;

    public MinStack() {
        xStack = new LinkedList<Integer>();
        minStack = new LinkedList<Integer>();
        minStack.push(Integer.MAX_VALUE);
    }

    public void push(int x) {
        xStack.push(x); // 将元素压入主栈
        minStack.push(Math.min(minStack.peek(), x)); // 更新最小值栈
    }

    public void pop() {
        xStack.pop(); // 弹出主栈顶元素
        minStack.pop(); // 弹出最小值栈顶元素
    }

    public int top() {
        return xStack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}
