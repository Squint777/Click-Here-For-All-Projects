package com.squin;

public class SingleLinkedList<T> {
    public Node<T> head = null;
    public Node<T> tail = null;
    public int count = 0;

    public void insertFirst(T value) {
        Node<T> current = new Node<T>(value, null);
        if (head == null) {
            head = tail = current;
            count++;
        } else {
            current.next = head;
            head = current;
            count++;
        }
    }

    public void insertLast(T value) {
        Node<T> current = new Node<T>(value, null);
        if (head == null) {
            head = tail = current;
            count++;
        } else {
            tail.next = current;
            tail = current;
            count++;
        }
    }

    public void insertAfter(T dest, T value) {
        Node<T> newNode = new Node<T>(value, null);
        if (head == null) {
            System.out.print("List Is Empty \n");
            return;
        }
        Node<T> current = head;
        while (current.next != null) {
            if (current.data.equals(dest)) {
                newNode.next = current.next;
                current.next = newNode;
                count++;
                return;
            }
            current = current.next;
        }
        if (current == tail && current.data.equals(dest)) {
            newNode.next = tail.next;
            tail = newNode;
            count++;
            return;
        }
        System.out.print("Destination Not Found \n");
    }

    public void insertInBetween(T beforeDest, T afterDest, T value) {
        Node<T> current = new Node<T>(value, null);
        if (head == null) {
            System.out.print("List Is Empty \n");
            return;
        }
        Node<T> n = head;
        while (n.next != null) {
            if (n.data.equals(beforeDest) && n.next.data.equals(afterDest)) {
                current.next = n.next;
                n.next = current;
                count++;
                return;
            }
            n = n.next;
        }
        System.out.print("Destination Not Found \n");
    }

    public void deleteFirst() {
        if (head == null) {
            System.out.print("List Is Empty \n");
            return;
        }
        if (head == tail) {
            head = null;
            tail = null;
            count--;
            return;
        }
        head = head.next;
    }

    public void deleteLast() {
        if (head == null) {
            System.out.print("List Is Empty \n");
            return;
        }
        if (head == tail) {
            head = null;
            tail = null;
            count--;
            return;
        }
        Node<T> current = head;
        while (current.next != null) {
            if (current.next.next == null) {
                tail = current;
                tail.next = null;
                count--;
                return;
            }
        }
    }

    public void deleteNode(T value) {
        Node<T> current = head;
        if (head == null) {
            System.out.print("List Is Empty \n");
            return;
        }
        if (current.data.equals(value)) {
            deleteFirst();
            return;
        }
        while (current.next != null) {
            if (current.next.data.equals(value)) {
                current.next = current.next.next;
                count--;
                return;
            }
        }
        System.out.print("Destination Not Found \n");
    }

    public void deleteAfterNode(T value) {
        if (head == null) {
            System.out.print("List Is Empty \n");
            return;
        }
        Node<T> current = head;
        while (current.next != null) {
            if (current.data.equals(value)) {
                Node<T> temp = current.next;
                if (temp.next == null) {
                    current.next = null;
                    count--;
                } else {
                    current.next = temp.next;
                    count--;
                }
                return;
            }
            current = current.next;
        }
        System.out.print("Destination Not Found \n");
    }

    public void displayList() {
        if (head == null) {
            System.out.print("List Is Empty \n");
            return;
        }
        Node<T> current = head;
        int index = 1;
        while (current != null) {
            System.out.print("Node Number: " + index + ", With Value: " + current.data.toString() + "\n");
            index++;
            current = current.next;
        }
    }

    public void displayFirst() {
        if (head == null) {
            System.out.print("List Is Empty \n");
            return;
        }
        System.out.print(head.data + "\n");
    }

    public void displayTail() {
        if (tail == null) {
            System.out.print("List Is Empty \n");
            return;
        }
        System.out.print(tail.data + "\n");
    }

    public void displayPreSussNode(T value) {
        Node<T> current = head;
        if (head == null) {
            System.out.print("List Is Empty \n");
            return;
        }
        while(count >= 3 && current.next.next != null){
            if(current.next.data.equals(value)){
                System.out.print("Predecessor: "+current.data.toString()+", Successor: "+current.next.next.data.toString()+"\n");
                return;
            }
            current = current.next;
        }
        System.out.print("Unable To Locate Predecessor/Seccessor \n");
    }

    public void displayCount(){
        System.out.print(count);
    }
}
