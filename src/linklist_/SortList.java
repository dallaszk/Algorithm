package linklist_;

/**
 * * 148. 排序链表
 * 给你链表的头节点 head ，请将其按 升序 排列并返回 排序后的链表 。
 * 你必须在 O(n log n) 时间复杂度和常数级空间复杂度下解决此问题。
 * * 示例 1：
 * 输入：head = [4,2,1,3]
 * 输出：[1,2,3,4]
 *
 * 英文：
 * Given the head of a linked list, sort the list in ascending order and return the sorted list.
 * You must solve the problem in O(n log n) time complexity and use only constant space.
 * * 思路：
 * 使用归并排序对链表进行排序。首先计算链表长度，然后逐步将链表分割成小段进行排序，最后合并这些小段。
 * 归并排序适合链表，因为它不需要额外的空间来存储节点，只需要指针操作。
 * * 时间复杂度：O(n log n)，其中 n 是链表的长度。
 * * 空间复杂度：O(1)，因为我们只使用了常数级的额外空间。
 *
 */

public class SortList {
    public ListNode sortList(ListNode head) {
        if (head == null) { // 空链表直接返回
            return head;
        }

        // 计算链表长度
        int length = 0;
        ListNode node = head;
        while (node != null) {
            length++;
            node = node.next;
        }

        // 哑节点，方便操作
        ListNode dummyHead = new ListNode(0, head);

        // 归并排序：子链表长度从1开始，每次翻倍
        for (int subLength = 1; subLength < length; subLength <<= 1) {
            ListNode prev = dummyHead; // 已排序部分的尾结点
            ListNode curr = dummyHead.next; // 当前待处理的起点

            // 逐个对子链表进行归并
            while (curr != null) {
                // 第一个子链表的头
                ListNode head1 = curr;

                // 找到第一个子链表的尾部
                for (int i = 1; i < subLength && curr.next != null; i++) {
                    curr = curr.next;
                }

                // 第二个子链表的头
                ListNode head2 = curr.next;
                curr.next = null; // 截断第一个子链表
                curr = head2; // 移动到第二个子链表

                // 找到第二个子链表的尾部
                for (int i = 1; i < subLength && curr != null && curr.next != null; i++) {
                    curr = curr.next;
                }

                // 记录下一个分段的起点
                ListNode next = null;
                if (curr != null) {
                    next = curr.next;
                    curr.next = null; // 截断第二个子链表
                }

                // 合并两个有序子链表
                ListNode merged = merge(head1, head2);
                prev.next = merged; // 连接到已排序链表

                // 将 prev 移动到合并后链表的尾部
                while (prev.next != null) {
                    prev = prev.next;
                }

                // 继续处理后续部分
                curr = next;
            }
        }
        return dummyHead.next; // 返回排序后的链表
    }

    // 合并两个有序链表
    public ListNode merge(ListNode head1, ListNode head2) {
        ListNode dummyHead = new ListNode(0);
        ListNode temp = dummyHead, temp1 = head1, temp2 = head2;

        // 两个指针逐步比较，归并排序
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

        // 处理剩余的节点
        if (temp1 != null) {
            temp.next = temp1;
        } else if (temp2 != null) {
            temp.next = temp2;
        }

        return dummyHead.next; // 返回合并后的链表
    }


}
