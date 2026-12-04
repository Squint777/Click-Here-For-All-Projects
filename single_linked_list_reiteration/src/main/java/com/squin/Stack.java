package com.squin;

public class Stack<T> {
    SingleLinkedList<T> stack = new SingleLinkedList<T>();

    public void push(T value){
        stack.insertFirst(value);
    }
    public T pop(){
        T temp = stack.head.data;
        stack.deleteFirst();
        return temp;
    }
    public T peek(){
        return stack.head.data;
    }
    public boolean isEmpty(){
        return stack.count == 0;
    }
    public int size(){
        return stack.count;
    }
}
