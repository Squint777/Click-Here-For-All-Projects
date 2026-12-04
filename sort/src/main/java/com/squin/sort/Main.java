package com.squin.sort;

public class Main {

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_BLUE = "\u001B[34m";

    public static void main(String[] args) {
        int[] arr = {4, 2, 3, 1, 7, 6, 8, 5, 9}; 
        ArrayFunctions.selectionSort(arr);
    }
}