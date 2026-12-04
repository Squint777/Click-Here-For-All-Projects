package com.squin;

public class DoubleLinkedList {
    public Node head = null;
    public Node tail = null;
    public int count = 0;

    public void insertFirst(Integer value) {
        Node newNode = new Node(value, null, null);
        if (head == null) {
            head = tail = newNode;
            count++;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
            count++;
        }
    }

    public void insertLast(Integer value) {
        Node newNode = new Node(value, null, null);
        if (head == null) {
            head = tail = newNode;
            count++;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
            count++;
        }
    }

    public void insertAfter(Integer dest, Integer value) {
        Node newNode = new Node(value, null, null);
        if (head == null) {
            System.out.print("List Is Empty \n");
            return;
        }
        Node current = head;
        while (current.next != null) {
            if (current.data.equals(dest)) {
                newNode.prev = current;
                newNode.next = current.next;
                newNode.prev.next = newNode;
                newNode.next.prev = newNode;
                count++;
                return;
            }
            current = current.next;
        }
        if (current == tail && current.data.equals(dest)) {
            insertLast(value);
            count++;
            return;
        }
        System.out.print("Destination Not Found \n");
    }

    public void insertInBetween(Integer beforeDest, Integer afterDest, Integer value) {
        Node newNode = new Node(value, null, null);
        if (head == null) {
            System.out.print("List Is Empty \n");
            return;
        }
        Node current = head;
        while (current.next != null) {
            if (current.data.equals(beforeDest) && current.next.data.equals(afterDest)) {
                newNode.next = current.next;
                newNode.prev = current;
                newNode.prev.next = newNode;
                newNode.next.prev = newNode;
                count++;
                return;
            }
            current = current.next;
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
        head.prev = null;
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
        tail = tail.prev;
        tail.next = null;

    }

    public void deleteNode(Integer value) {
        Node current = head;
        if (head == null) {
            System.out.print("List Is Empty \n");
            return;
        }
        if (current.data.equals(value)) {
            deleteFirst();
            return;
        }
        while (current.next != null) {
            if (current.data.equals(value)) {
                current.prev.next = current.next;
                current.next.prev = current.prev;
                count--;
                return;
            }
            current = current.next;
        }
        if(current == tail && current.data.equals(value)){
            deleteLast();
        }
        System.out.print("Destination Not Found \n");
    }

    public void deleteAfterNode(Integer value) {
        if (head == null) {
            System.out.print("List Is Empty \n");
            return;
        }
        Node current = head;
        while (current.next != null) {
            if (current.data.equals(value)) {
                Node temp = current.next;
                if (temp.next == null) {
                    current.next = null;
                    count--;
                } else {
                    current.next = temp.next;
                    temp.next.prev = current;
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
        Node current = head;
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

    public void displayPreSussNode(Integer value) {
        Node current = head;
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


    // Works exclusively when the array class is present

    public Array toArray(){
        Array array = new Array();
        Node current = head;
        while(current!=null){
            array.addElement(current.data);
            current = current.next;
        }
        return array;
    }
}
