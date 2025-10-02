package linklist_;
/**
 * 25. K 个一组翻转链表
 * 给你一个链表的头节点 head，每 k 个节点一组进行翻转，并返回修改后的链表。
 * 如果节点总数不是 k 的整数倍，那么请将最后剩余的节点保持原有顺序。
 * 你不能只是单纯的改变节点内部的值，而是需要实际进行节点交换。
 *
 * 示例：
 * 输入：head = [1,2,3,4,5], k = 2
 * 输出：[2,1,4,3,5]
 *
 * 英文：
 * Given the head of a linked list, reverse the nodes of the list k at a time and return the modified list.
 * k is a positive integer and is less than or equal to the length of the linked list.
 * If the number of nodes is not a multiple of k then left-out nodes in the end should remain as it is.
 *
 * 思路：
 * 使用双指针法，找到每个k个节点的末尾，然后进行反转操作。
 */

public class ReverseKGroup {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode pre = dummy;

        while (true) {
            ListNode end = pre;
            for (int i = 0; i < k && end != null; i++) {
                end = end.next;
            }
            if (end == null)
                break; // 不够k个，结束

            ListNode nextGroupHead = end.next; // 保存下一段的起点
            pre = reverse(pre, nextGroupHead);
        }

        return dummy.next;
    }

    public ListNode reverse(ListNode begin, ListNode nextGroupHead) {
        ListNode prev = nextGroupHead;
        ListNode curr = begin.next;
        ListNode first = curr; // 反转后的尾巴

        while (curr != nextGroupHead) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        begin.next = prev;
        return first; // 返回下一组的 pre
    }
}
