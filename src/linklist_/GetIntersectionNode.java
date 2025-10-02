package linklist_;

/**
 * 给你两个单链表的头节点 headA 和 headB ，
 * 请你找出并返回两个单链表相交的起始节点。
 * 如果两个链表没有交点，返回 null 。
 * 示例：
 * 输入：headA = [4,1,8,4,5], headB = [5,0,1,8,4,5]
 * 输出：Intersected at '8'
 * 解释：相交节点的值为 8 （注意，如果两个链表相
 * 交，则该值不为 0）。
 *
 * 英文：
 * Given the heads of two singly linked-lists headA and headB, return the node at which the two lists intersect. If the two linked lists have no intersection at all, return null.
 * The test cases are generated such that there are no cycles anywhere in the entire linked structure.
 *
 * Note that the linked lists must retain their original structure after the function returns.
 *
 *思路：
 * 1. 使用双指针法，两个指针分别遍历两个链表。
 * 2. 当一个指针到达链表末尾时，将其指向另一个链表的头节点。
 * 3. 当两个指针相遇时，即为相交节点。
 * 4. 如果两个链表没有相交，则两个指针最终都会指向 null。
 * 时间复杂度：O(m + n)，其中 m 和 n 分别是两个链表的长度。
 *
 * 对于第二种解法，要点在于将两个链表的右端对齐。一旦两个链表存在相交，由于长度已经对齐所以两个指针一定能交点处相遇。
 * 假设：
 *
 * 链表 A 长度为 m = a + c （前段 a，公共段 c）
 * 链表 B 长度为 n = b + c （前段 b，公共段 c）
 *
 * 我们让：
 * 指针 pA 先走 A，再走 B；
 * 指针 pB 先走 B，再走 A。
 *
 * 他们走的路径长度：
 * pA: a + c + b
 * pB: b + c + a
 *
 * 都走了 a + b + c 的长度后，会在交点处 相遇，或者同时走到 None（如果没有交点）。
 */

public class GetIntersectionNode {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null)
            return null;

        ListNode pA = headA, pB = headB;
        while (pA != pB) {
            pA = pA == null ? headB : pA.next;
            pB = pB == null ? headA : pB.next;
        }

        return pA;

    }
}
