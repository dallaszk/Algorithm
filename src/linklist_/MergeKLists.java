package linklist_;

/**
 * 23. 合并 K 个升序链表
 * 给你一个链表数组 lists， 每个链表都已经按升序排列。
 * 请你将所有链表合并到一个升序链表中，返回合并后的链表。
 * * 示例 1：
 * 输入：lists = [[1,4,5],[1,3,4],[2,6]]
 * 输出：[1,1,2,3,4,4,5,6]
 *
 * 英文：
 * Given an array of linked lists, each list is sorted in ascending order.
 * Merge all the linked lists into one sorted linked list and return it.
 *
 * 思路：
 * 使用分治法，将链表数组两两合并，直到只剩下一个链表。
 * 时间复杂度为 O(N log K)，其中 N 是所有链表节点的总数，K 是链表的数量。
 * 空间复杂度为 O(1)，因为我们只使用了常数级的额外空间。
 *
 */

public class MergeKLists {
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists.length == 0)
            return null;
        if (lists.length == 1)
            return lists[0];
        int n = lists.length;
        while (n > 1) {
            int k = (n + 1) / 2; // 向上取整，确保每次合并的数量是偶数
            for (int i = 0; i < n / 2; i++) { // 合并每对链表
                lists[i] = merge(lists[i], lists[i + k]);
            }
            n = k; // 更新n为合并后的链表数量
        }
        return lists[0]; // 返回最终合并后的链表
    }

    // 合并两个有序链表
    public ListNode merge(ListNode head1, ListNode head2) {
        ListNode dummyHead = new ListNode(-1);
        ListNode temp = dummyHead, temp1 = head1, temp2 = head2;
        while (temp1 != null && temp2 != null) {
            if (temp1.val <= temp2.val) {
                temp.next = temp1;
                temp1 = temp1.next;

            } else {
                temp.next = temp2;
                temp2 = temp2.next;
            }
            temp = temp.next;

        }

        if (temp1 != null) {
            temp.next = temp1;
        } else if (temp2 != null) {
            temp.next = temp2;
        }

        return dummyHead.next;

    }
}
