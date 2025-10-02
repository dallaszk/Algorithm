package linklist_;


/**
 * 合并两个有序链表
 *
 * 给你两个有序链表 l1 和 l2，请你将它们合并为一个新的 升序 链表并返回。
 * 新链表是通过拼接给定的两个链表的所有节点组成的。
 * * 英文：
 * * Merge two sorted linked lists and return it as a new sorted list.
 * * The new list should be made by splicing together the nodes of the first two lists.
 * * 思路：
 * * 使用一个虚拟头节点来简化合并过程。
 * * 使用两个指针分别遍历 l1 和 l2，比较它们的值，将较小的节点添加到新链表中。
 * * 当一个链表遍历完后，将另一个链表的剩余部分直接连接到新链表的末尾。
 * * 时间复杂度：O(n + m)，其中 n 和 m 分别是 l1 和 l2 的长度。
 * * 空间复杂度：O(1)，只使用了常数级别的额外空间。
 *
 */

public class MergeTwoLists {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode p = new ListNode(-1);
        ListNode head = p;
        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                p.next = list1;
                list1 = list1.next;
            } else {
                p.next = list2;
                list2 = list2.next;
            }
            p = p.next;
        }

        p.next = (list1 != null) ? list1 : list2; // 将剩余的链表连接到新链表的末尾
        return head.next;
    }

}
