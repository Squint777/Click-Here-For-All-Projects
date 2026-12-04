package com.squin;

public class Queue<T> {
    
    SingleLinkedList<T> queue = new SingleLinkedList<T>();
    public void enqueue(T value) {
        queue.insertLast(value);   
    }

    public void dequeue() {
        queue.deleteFirst();
    }

    public int size() {
        return (int)queue.count;
    }


    public boolean isEmpty() {
        if(queue.count == 0)
            return true;
        else
            return false;
    }

    public void printQueue(){
        int counter = queue.count;
        Node<T> current = queue.head;
        while(counter!= 0){
            System.out.print(current.data + ", ");
            counter--;
            current = current.next;
        }
        System.out.println();
    }

    public void element(){
        queue.displayFirst();
    }
    
}
