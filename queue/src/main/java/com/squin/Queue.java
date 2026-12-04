package com.squin;



public class Queue<T> implements QueueInterface<T>{
    public SingleNode<T> head;
    public SingleNode<T> tail;
    public int count = 0;
    @Override
    public void enqueue(T value) {
        SingleNode<T> newNode = new SingleNode<>(value);
        if(head != null){
            tail.next = newNode;
            tail = newNode;
            count++;
        }
        else{
            head = tail = newNode;
            count++;
        }
            
    }

    @Override
    public T dequeue() {
        if(head == null){
            return null;
        }
        else if(head == tail){
            count--;
            T deletedValue = head.data;
            head = tail = null;
            return deletedValue;
        }
        else{
            count--;
            T deletedValue = head.data;
            head = head.next;
            return deletedValue;
        }
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public boolean isEmpty() {
        if(count == 0)
            return true;
        else
            return false;
    }

    public void printQueue(){
        int counter = count;
        SingleNode<T> current = head;
        while(counter!= 0){
            System.out.print(current.data + ", ");
            counter--;
            current = current.next;
        }
        System.out.println();
    }

    public T element(){
        if(head == null){
            return null;
        }
        else
            return head.data;
    }
    
}
