package com.squin.graph;

public class Node<T> { // DoubleNode
    public T data;
    public Node<T> next;
    public Node<T> prev;
    Node(T value, Node<T> prev, Node<T> next){
        this.data = value;
        this.prev = prev;
        this.next = next;
    }
}
