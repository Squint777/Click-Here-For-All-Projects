package com.squin;

public class Node<T> { //SinlgeNode
    public T data;
    public Node<T> next;

    Node(T data, Node<T> next) {
        this.data = data;
        this.next = next;
    }
}
