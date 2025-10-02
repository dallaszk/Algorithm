package linklist_;

/**
 * 给定一个链表，删除链表的倒数第 n 个节点，并返回链表的头节点。
 * * 英文：
 * * Given the head of a linked list, remove the nth node from the end of the list and return its head.
 * * The list is guaranteed to have at least n nodes.
 * * 思路：
 * * 使用快慢指针法，先让快指针走 n 步，然后慢指针和快指针一起走，直到快指针到达链表末尾。
 * * 此时慢指针所指的节点就是要删除的节点的前一个节点。
 * * * 特殊情况：如果要删除的节点是头节点，则直接返回头节点的下一个节点。
 * * 时间复杂度：O(L)，其中 L 是链表的长度。
 * * 空间复杂度：O(1)，只使用了常数级别的额外空间。
 */

public class RemoveNthFromEnd {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode slow = head, fast = head, pre = null;
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        while (fast != null) {
            pre = slow;
            slow = slow.next;
            fast = fast.next;
        }

        if (slow == head) {
            return head.next;
        } else {
            pre.next = slow.next;
        }
        return head;
    }
}
