package linklist_;

/**
 * 给你两个 非空 链表 l1 和 l2，它们表示两个非负整数。它们每位数字都是按照 逆序 的方式存储的，
 * 并且每个节点只能存储 一位 数字。
 * 请你将两个数相加，并以相同形式返回一个表示和的链表。
 * 可以假设除了数字 0 之外，这两个数都不会以 0 开头。
 *
 * 英文：
 * You are given two non-empty linked lists representing two non-negative integers.
 * The digits are stored in reverse order, and each of their nodes contains a single digit.
 * Add the two numbers and return it as a linked list.
 * The digits are stored in reverse order, which means the 1's digit is at the head of the list.
 * * You may assume the two numbers do not contain any leading zero, except the number 0 itself.
 * * 思路：
 * * 使用一个变量 carry 来记录进位，初始值为 0。
 * * * 遍历两个链表 l1 和 l2，逐位相加，并将结果存储在新的链表中。
 * * * 如果两个链表长度不一致，则将较短的链表补齐。
 * * * * 如果相加后有进位，则在最后添加一个新的节点。
 * * * 时间复杂度：O(max(n, m))，其中 n 和 m 分别是 l1 和 l2 的长度。
 *
 */

public class AddTwoNumbers {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int carry = 0;
        int val = 0;
        ListNode curr = new ListNode(-1);
        ListNode l3 = curr;
        while (l1 != null && l2 != null) {
            // 同时遍历两个链表
            val = (l1.val + l2.val + carry) % 10;
            ListNode node = new ListNode(val);
            carry = (l1.val + l2.val + carry) / 10;
            curr.next = node;
            curr = curr.next;
            l1 = l1.next;
            l2 = l2.next;
        }

        while (l1 != null) { // 遍历 l1
            val = (l1.val + carry) % 10;
            ListNode node = new ListNode(val);
            carry = (l1.val + carry) / 10;
            curr.next = node;
            curr = curr.next;
            l1 = l1.next;
        }
        while (l2 != null) { // 遍历 l2
            val = (l2.val + carry) % 10;
            ListNode node = new ListNode(val);
            carry = (l2.val + carry) / 10;
            curr.next = node;
            curr = curr.next;
            l2 = l2.next;
        }

        if (carry == 1) { // 如果最后还有进位，则添加一个新的节点
            ListNode node = new ListNode(carry);
            curr.next = node;
//            curr = curr.next;
        }

        return l3.next;

    }
}
