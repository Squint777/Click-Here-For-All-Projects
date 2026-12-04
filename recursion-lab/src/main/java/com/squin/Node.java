package com.squin;

public class Node { // DoubleNode
    public Integer data;
    public Node next;
    public Node prev;
    Node(Integer value, Node prev, Node next){
        this.data = value;
        this.prev = prev;
        this.next = next;
    }
}
