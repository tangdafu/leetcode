package org.example.medium;

class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class 反转链表II {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode hair = new ListNode();
        ListNode pre = new ListNode();
        hair.next = head;
        pre = hair;
        right = right -left;
        while (left - 1 > 0) {
            pre = head;
            head = head.next;
            left--;
        }
        ListNode tail = head;

        while (right > 0) {
            tail = tail.next;
            right--;
        }
        pre.next = null;

        ListNode last = tail.next;

        tail.next = null;

        reverse(head);

        pre.next = tail;
        head.next = last;

        return hair.next;

    }

    public ListNode reverse(ListNode head) {
        ListNode pre = null;
        while (head != null && head.next != null) {
            ListNode next = head.next;
            head.next = pre;
            pre = head;
            head = next;
        }
        head.next = pre;
        return head;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1,new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));

        反转链表II x = new 反转链表II();
        x.reverseBetween(head, 2, 4);
    }
}
