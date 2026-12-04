package main.java;
public class Node<T>{
        T data;
        Node<T> next;
        Node(T data, Node<T> next){
            this.data=data;
            this.next = next;
        }
        Node<T> getNext(){
            return next;
        }
        void setNext(Node<T> next){
            this.next = next;
        }
    }
