package com.squin;

public class Array {
        Integer[] array = new Integer[0];
        public void addElement(Integer newElement){
            Integer[] temp = new Integer[array.length+1];
            if(array.length>0){
                System.arraycopy(array, 0, temp, 0, array.length);
            }
                
            temp[temp.length-1] = newElement;
            array = temp;
        }

        public DoubleLinkedList toLinkedList(){
            DoubleLinkedList list = new DoubleLinkedList();
            for(Integer element: array){
                list.insertLast(element);
            }
            return list;
        }

        public void reverse(){
            Integer[] temp = new Integer[array.length];
            for(int i = array.length-1, j = 0; i>=0; i++, j--){
                temp[j] = array[i];
            }
            array = temp;
        }
        public void print(){
            for(Integer element: array){
                System.out.print(element + " ");
            }
        }
        
}
