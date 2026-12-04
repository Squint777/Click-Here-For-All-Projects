package com.squin;

public interface QueueInterface<T> {
    public void enqueue(T value);
    public T dequeue();
    public int size();
    public boolean isEmpty();
}
