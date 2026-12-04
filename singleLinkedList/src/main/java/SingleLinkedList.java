package main.java;

public class SingleLinkedList<T> {
    private Node<T> head = null;
    private Node<T> tail = null;

    public void addFirst(T value) {
        Node<T> current = new Node<T>(value, null);
        if (head == null) {
            head = tail = current;
        } else {
            current.next = head;
            head = current;
        }
    }

    public void addLast(T value) {
        Node<T> current = new Node<T>(value, null);
        if (tail == null) {
            tail = head = current;
        } else {
            tail.next = current;
            tail = current;
        }
    }

    public void addAfter(T value, T dest) {
        Node<T> current = new Node<T>(value, null);
        if (head == null) {
            System.out.println("List Is Empty");
            return;
        }
        Node<T> n = head;
        while (n != null) {
            if (n.data.equals(dest)) {
                current.next = n.next;
                n.next = current;
                return;
            }
            n = n.next;
        }
        System.out.println("Destination Not Found ");
    }
    public void addInBetween(T beforeDest, T afterDest, T value){
        Node<T> current = new Node<T>(value, null);
        if (head == null) {
            System.out.println("List Is Empty");
            return;
        }
        Node<T> n = head;
        while (n.next != null) {
            if (n.data.equals(beforeDest) && n.next.data.equals(afterDest)) {
                current.next = n.next;
                n.next = current;
                return;
            }
            n = n.next;
        }
        System.out.println("Destination Not Found ");
    }

    public void print() {
        System.out.print("");
    }
}
