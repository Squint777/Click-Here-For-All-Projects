package com.squin;

class Queue<T>{
    int front = 0;
    int rear = 0;
    T[] array;

    Queue(int capacity){
        array = (T[]) new Object[capacity];
    }
    boolean isEmpty(){
        return front == rear;
    }
    boolean isFull(){
        return (rear+1)%array.length == front;
    }
    void inqueue(T value){
        array[rear] = value;
        rear = (rear+1)%array.length;
    }
    void dequeue(){
        front = (front+1)%array.length;
    }
    void displayAll(){
        for(int i = front; i != rear; i = (i+1)%array.length);
    }

}