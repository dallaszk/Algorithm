package linklist_;

/**
 * 判断链表是否为回文
 * 给你一个单链表的头节点 head ，请你判断该链表是否为回文链表。如果是，返回 true ；否则，返回 false 。
 * 英语：
 * Given the head of a singly linked list, return true if it is a palindrome.
 * 思路：
 * 快慢指针找中点，翻转前链做对比
 */

public class IsPalindrome {
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null)
            return true;

        // 快慢指针找中点
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 如果链表是奇数长度，跳过中间节点
        if (fast != null) {
            slow = slow.next;
        }

        // 反转后半部分
        ListNode prev = null, curr = slow;
        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }

        // 对比前后部分
        ListNode p1 = head, p2 = prev;
        while (p2 != null) {
            if (p1.val != p2.val)
                return false;
            p1 = p1.next;
            p2 = p2.next;
        }

        return true;
    }
}
