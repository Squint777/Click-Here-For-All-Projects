package com.squin;

public class Stack<T>{
    int front = -1;
    T[] array;
    int count;
    Stack(int capacity){
        array = (T[])new Object[capacity];
    }
    boolean isFull(){
        return count == array.length;
    }
    boolean isEmpty(){
        return count == 0;
    }
    void push(T value){
        if(isFull()){
            return;
        }
        array[++front] = value;
        count++;
    }
    void pop(){
        if(isEmpty()){
            return;
        }
        count--;
        front--;
    }
    T peek(){
        if(isEmpty()){
            return null;
        }
        return array[front];
    }

    void displayAll(){
        for(int i = front; i >= 0; i--){
            System.out.println(array[i].toString());
        }
    }
 }