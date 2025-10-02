package linklist_;

/**
 * 反转链表
 * 给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。
 *
 * 示例 1：
 * 输入：head = [1,2,3,4,5]
 * 输出：[5,4,3,2,1]
 *
 * 示例 2：
 * 输入：head = [1,2]
 * 输出：[2,1]
 *
 * 英文：
 * Reverse a singly linked list.
 * You are given the head of a singly linked list. Reverse the list, and return the reversed list.
 *
 * 思路：
 * 头插法是反转链表的常用方法。我们可以使用三个指针来实现：
 * 1. prev 指针指向前一个节点，初始为 null。
 * 2. curr 指针指向当前节点，初始为 head。
 * 3. nextTemp 指针用于保存当前节点的下一个节点。
 */

public class ReverseList {
    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head; // 如果链表为空或只有一个节点，直接返回
        }

        ListNode prev = null; // 前一个节点
        ListNode curr = head; // 当前节点

        while (curr != null) {
            ListNode nextTemp = curr.next; // 保存下一个节点
            curr.next = prev; // 反转当前节点的指针
            prev = curr; // 移动前一个节点到当前节点
            curr = nextTemp; // 移动到下一个节点
        }

        return prev; // 返回新的头节点
    }
}
