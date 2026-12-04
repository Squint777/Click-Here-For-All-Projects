package com.squin;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

    }

    public static Integer sumRecursion(DoubleLinkedList list){
        Node current = list.head;
        return sumRecursion(current);

    }
    private static Integer sumRecursion(Node current){
        if(current == null)
            return 0;
        return 1 + sumRecursion(current.next);
    }


    public static Integer maxRecursion(DoubleLinkedList list){
        if(list.head == null)
            return null;
        return maxRecursion(list.head).data;
    }

    private static Node maxRecursion(Node current){
        if(current.next == null){
            return current;
        }
        Node temp = maxRecursion(current.next);
        if(current.data > temp.data)
            return current;
        else
            return temp;
    }

    public static boolean searchRec(DoubleLinkedList list, Integer value){
        return searchRec(list.head, value);
    }
    private static boolean searchRec(Node current, Integer value){
        if(current == null){
            return false;
        }
        if(current.data == value){
            return true;
        }
        return searchRec(current.next, value);
    }

    public static void searchDiv5or6(DoubleLinkedList list){
        System.out.println();
        searchDiv5or6(list.head);
    }
    private static void searchDiv5or6(Node current){
        if(current == null){
            return;
        }
        if(current.data%5 == 0 || current.data%6 == 0){
            System.out.print(current.data + "  ");
        }
        searchDiv5or6(current.next); 
    }





    /* 
    public static int power(int base, int exp) {

        if (exp == 0)
            return 1;
        return base * power(base, --exp);
    }

    public static int crazySum(int base) {
        if (base > 9) {
            return -1;
        }
        if (base <= 0) {
            return 1;
        }
        return (power(base, base)) + crazySum(--base);
    }

    public static boolean search(Object[] array, Object target){
        return search(array, target, 0);
    }

    public static boolean search(Object[] array, Object target, int index){
        if(index == array.length)
            return false;
        
        if(array[index].equals(target))
            return true;
        return search(array, target, index+1);
    }

    public static Object[] appendToArray(Object[] array, Object element){
        Object[] newArray = new Object[array.length+1];
        System.arraycopy(array, 0, newArray, 0, array.length);
        newArray[newArray.length-1] = element;
        return newArray;
    }

    public static Object[] reverseArray(Object[] array) {
        if(array.length <= 1){
            return array;
        }
        return appendToArray(reverseArray(Arrays.copyOfRange(array,1,array.length)), array[0]);
    }

    /*public static Object[] reverseArray(Object[] array, int start, int end) {
        if (start >= end) {
            return null;
        }
        Object temp = array[start];
        array[start] = array[end];
        array[end] = temp;
        return reverseArray(array, start + 1, end - 1);
    }*/

}
