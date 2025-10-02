package linklist_;

/**
 * 给定一个链表的头节点  head ，返回链表开始入环的第一个节点。 如果链表无环，则返回 null。
 *
 * 如果链表中有某个节点，可以通过连续跟踪 next 指针再次到达，则链表中存在环。 为了表示给定链表中的环，评测系统内部使用整数 pos 来表示链表尾连接到链表中的位置（索引从 0 开始）。如果 pos 是 -1，则在该链表中没有环。注意：pos 不作为参数进行传递，仅仅是为了标识链表的实际情况。
 *
 * 不允许修改 链表。
 *
 * 英文：
 * Given the head of a linked list, return the node where the cycle begins. If there is no cycle, return null.
 * There is a cycle in a linked list if there is some node in the list that can
 * be reached again by continuously following the next pointer.
 *
 * Internally, pos is used to denote the index of the node that tail's next pointer is connected to (0-indexed). Note that pos is not passed as a parameter.
 *
 * Return null if there is no cycle in the linked list.
 *
 * 思路：
 * 使用快慢指针法，慢指针每次走一步，快指针每次走两步，如果有环，则快指针会追上慢指针。
 * 如果快指针走到链表末尾，则说明没有环。
 * 当快慢指针相遇时，使用另一个指针从头开始走，和慢指针一起走，直到相遇，这时相遇的节点就是环的入口节点。
 * 时间复杂度：O(n)，其中 n 是链表中的节点数。
 * 空间复杂度：O(1)，只使用了常数级别的额外空间。
 */

public class DetectCycle {
    public ListNode detectCycle(ListNode head) {
        if (head == null) return null;
        ListNode slow = head, fast = head;
        while (fast != null) {
            slow = slow.next;
            if (fast.next != null) {
                fast = fast.next.next;
            } else {
                return null;
            }

            if (slow == fast) {
                //用另一个指针从头开始走，和慢指针一起走，直到相遇
                ListNode ptr = head;
                while (ptr != slow) {
                    ptr = ptr.next;
                    slow = slow.next;
                }

                return ptr;
            }
        }

        return null;

    }
}
