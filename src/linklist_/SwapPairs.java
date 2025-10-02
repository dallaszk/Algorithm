package linklist_;

/**
 * 24
 * 给你一个链表，两两交换其中相邻的节点，并返回交换后的链表。
 * 你必须在不修改节点值的情况下完成本题（即，只能进行节点交换）。
 * <p>
 * 英文：
 * Given a linked list, swap every two adjacent nodes and return its head.
 * You must solve the problem without modifying the values in the list's nodes (i.e., only nodes themselves may be changed).
 * <p>
 * 思路：
 * 使用一个虚拟头节点来简化交换过程。
 * 使用三个指针分别指向前一个节点、当前第一个节点和当前第二个节点，进行两两交换。
 * 时间复杂度：O(n)，其中 n 是链表中的节点数。
 * 空间复杂度：O(1)，只使用了常数级别的额外空间。
 */

public class SwapPairs {
    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode pre = new ListNode(-1);
        ListNode first = head, second = head.next, after = second.next;
        head = second;
        while (true) {
            pre.next = second;
            first.next = after;
            second.next = first;
            if (after == null || after.next == null)
                break;
            pre = first;
            first = after;
            second = first.next;
            after = second.next;
        }
        return head;
    }

    //递归只需要看一组数据的交换，判断出递归的条件即可
    public static ListNode swapPairsRecursion(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode newHead = head.next;
        head.next = swapPairsRecursion(newHead.next);
        newHead.next = head;
        return newHead;
    }


}
