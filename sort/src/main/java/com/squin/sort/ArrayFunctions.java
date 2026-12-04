package com.squin.sort;

public class ArrayFunctions {
    public static final String RESET = "\u001B[0m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String YELLOW = "\u001B[33m";
    public static final String LOW_INTENSITY = "\u001B[2m";
    int[] array = new int[10];

    public boolean linearSearch(int value) {
        for (int n : array) {
            if (n == value)
                return true;
        }
        return false;
    }

    public boolean searchBST(int[] tree, int index, int target) {
        if (index >= tree.length)
            return false;

        if (tree[index] == target)
            return true;

        if (target < tree[index])
            return searchBST(tree, 2 * index + 1, target);
        else
            return searchBST(tree, 2 * index + 2, target);
    }

    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
                for (int n : arr) {
                    if (n == arr[i]) {
                        System.out.print(YELLOW + n + RESET + " ");
                    } else if (n == arr[j]) {
                        System.out.print(MAGENTA + n + RESET + " ");
                    } else if (n == arr[min]) {
                        System.out.print(CYAN + n + RESET + " ");
                    }

                    else {
                        System.out.print(LOW_INTENSITY + n + RESET + " ");
                    }
                }

                System.out.println();

            }
            if (i != min) {
                int temp = arr[i];
                arr[i] = arr[min];
                arr[min] = temp;
            }
            System.out.println();

        }

    }

    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int n : arr) {
                System.out.print(YELLOW + n + RESET + " ");
            }
            System.out.println();
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                    for (int n : arr) {
                        if (n == arr[j] || n == arr[j + 1])
                            System.out.print(MAGENTA + n + RESET + " ");
                        else {
                            System.out.print(LOW_INTENSITY + n + RESET + " ");
                        }
                    }
                    System.out.println();
                } else {
                    for (int n : arr) {
                        if (n == arr[j] || n == arr[j + 1])
                            System.out.print(CYAN + n + RESET + " ");
                        else {
                            System.out.print(LOW_INTENSITY + n + RESET + " ");

                        }
                    }
                    System.out.println();
                }
            }
        }
    }

    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int insertedValue = arr[i];
            int j = i;
            for (int n : arr) {
                if (n == arr[j]) {
                    System.out.print(CYAN + n + RESET + " ");
                } else
                    System.out.print(LOW_INTENSITY + n + RESET + " ");
            }
            System.out.println();
            while (j > 0 && arr[j - 1] > insertedValue) {
                arr[j] = arr[j - 1];
                j--;
                arr[j] = insertedValue;
                for (int n : arr) {
                    if (n == arr[j]) {
                        System.out.print(CYAN + n + RESET + " ");
                    } else if (n == arr[j + 1])
                        System.out.print(MAGENTA + n + RESET + " ");
                    else
                        System.out.print(LOW_INTENSITY + n + RESET + " ");

                }
                System.out.println();

            }

        }
    }

    public static void mergeSort(int[] arr) {
        if (arr.length <= 1)
            return;

        int mid = arr.length / 2;

        int[] left = new int[mid];
        int[] right = new int[arr.length - mid];

        System.arraycopy(arr, 0, left, 0, mid);
        System.arraycopy(arr, mid, right, 0, arr.length - mid);

        mergeSort(left);
        mergeSort(right);

        merge(arr, left, right);
    }

    private static void merge(int[] arr, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }

        while (i < left.length) {
            arr[k++] = left[i++];
        }

        while (j < right.length) {
            arr[k++] = right[j++];
        }
    }

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);

            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp; 

        return i + 1;
    }

    public static void heapSort(int[] arr) {
        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    private static void heapify(int[] arr, int heapSize, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < heapSize && arr[left] > arr[largest]) {
            largest = left;
        }

        if (right < heapSize && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, heapSize, largest);
        }
    }

}
