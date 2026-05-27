package org.example.medium;

import java.util.*;

class Node{
    int key;
    int value;
    Node pre;
    Node next;
    public Node(int key, int value, Node pre, Node next){
        this.key = key;
        this.value = value;
        this.next = next;
        this.pre = pre;
    }
}

public class LRU缓存 {
    Map<Integer, Node> map;

    Node head;


    int capacity;

    public LRU缓存(int capacity) {
        this.capacity = capacity;
        this.map  = new HashMap<>(capacity);
        this.head = null;
    }

    public int get(int key) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            moveToHead(node);
            return node.value;
        }
        return -1;
    }



    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            moveToHead(node);
            node.value = value;
        } else {
            if (map.size() >= capacity) {
                Node node = head;
                while (node.next != null) node = node.next;

                if (node.pre != null) {
                    node.pre.next = null;
                }
                map.remove(node.key);

                node = new Node(key, value, null, head);
                if (head != null) head.pre = node;
                head = node;

                map.put(key, node);

            } else {
                Node node = new Node(key, value, null, head);

                if (head != null){
                    head.pre = node;
                }
                head = node;
                map.put(key, node);


            }
        }
    }

    private void moveToHead(Node node) {
        if (node == head) return;

        Node pre = node.pre;
        Node next = node.next;
        if (pre != null) {
            pre.next = next;
        }
        if (next != null) {
            next.pre = pre;
        }


        node.pre = null;
        node.next = head;
        if (head != null) head.pre = node;
        head = node;
    }

    public static void main(String[] args) {
        LRU缓存 lru = new LRU缓存(1);
        lru.put(2, 1);
        lru.get(2);
        lru.put(3, 2);
        lru.get(2);
        lru.get(3);
    }


}
