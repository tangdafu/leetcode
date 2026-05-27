package org.example.hard;

import java.util.List;

public class K个一组翻转链表 {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode hair = new ListNode(-1);
        ListNode pre = hair;
        hair.next = head;
        int i = 0;
        while (head != null) {
            i++;
            if (i % k == 0) {
                ListNode next = head.next;
                head.next = null;
                ListNode tail = pre.next;
                pre.next = null;
                reverseLink(tail, head);
                pre.next = head;
                tail.next = next;

                pre = tail;
                head = next;
            } else {
                head = head.next;
            }
        }


        return hair.next;
    }

    void reverseLink(ListNode head, ListNode tail){
        ListNode pre = null;
        ListNode cur = head;
        ListNode next = null;
        while (cur != tail) {
            next = cur.next;
            cur.next = pre;
            pre = cur;
            cur = next;
        }
        cur.next = pre;
    }

    public static void main(String[] args) {
        K个一组翻转链表 kge = new K个一组翻转链表();
        ListNode node = kge.reverseKGroup(new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5))))), 2);
        while (node != null) {
            System.out.println(node.val);
            node = node.next;
        }
    }

}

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
