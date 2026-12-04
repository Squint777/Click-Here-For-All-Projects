package com.squin;

public class QueueWithArray<T> implements QueueInterface<T>{
    T[] array;
    int front = 0;
    int rear = 0;
    int count = 0;

    public QueueWithArray(int capacity){
        array = (T[])new Object[capacity];
    }
    @Override
    public void enqueue(T value) {
        if(isFull()){
            return;
        }
        array[rear] = value;
        rear = (rear+1)%array.length;
        count++;
    }

    @Override
    public T dequeue() {
        if(isEmpty()){
            return null;
        }
        T deletedValue = array[front];
        front = (front+1) %array.length;
        count--;
        return deletedValue;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public boolean isEmpty() {
        if(size() == 0){
            return true;
        }
        return false;
    }
    public boolean isFull(){
        return size() == array.length;
    }

    public void printQueue(){
        if(isEmpty()){
            return;
        }

        int index = front;
        do{
            System.out.print(array[index] + ", ");
            index = (index+1) %array.length;
        }while(index!=rear);
        System.out.println();
    }
    public T element(){
        if(isEmpty()){
            return null;
        }
        return array[front]; 
    }
    
}
