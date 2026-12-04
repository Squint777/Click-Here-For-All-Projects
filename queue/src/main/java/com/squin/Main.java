package com.squin;

public class Main {
    public static void main(String[] args) {
        QueueWithArray<Integer> queue = new QueueWithArray<>(5);
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(4);
        queue.printQueue();
        System.out.println("queue.element(): "+ queue.element());
        System.out.println("queue.dequeue(): "+ queue.dequeue());
        queue.printQueue();
        System.out.println("queue.dequeue(): "+ queue.dequeue());
        queue.printQueue();
        System.out.println("queue.enqueue(\"IE\"): ");
        queue.enqueue(5);
        queue.printQueue();
        System.out.println("queue.dequeue(): "+ queue.dequeue());
        queue.printQueue();
    }
}