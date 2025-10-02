package linklist_;

/**
 * 给你单链表的头节点 head 和两个整数 left 和 right ，其中 left <= right 。请你反转从位置 left 到位置 right 的链表节点，返回 反转后的链表 。
 */


public class ReverseBetween {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null) {
            return null;
        }
        if (left == right) {
            return head;
        }
        int count = 1;
        ListNode pre = new ListNode(-1);
        pre.next = head;
        ListNode begin = pre;
        while (count != left) {
            pre = pre.next;
            count++;
        }
        System.out.println("pre.val = " + pre.val);
        ListNode cur = pre.next;
        ListNode back;

        while(count!= right){
            back = cur.next;
            cur.next = back.next;
            back.next = pre.next;
            pre.next = back;
            count++;
        }

        return begin.next;

    }

    public static void main(String[] args) {
        ReverseBetween reverseBetween = new ReverseBetween();
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next = new ListNode(6);

        ListNode result = reverseBetween.reverseBetween(head, 2, 4);
        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
    }
}
