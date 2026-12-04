import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter The Desired Length For The Array: ");
        int arrayLength = input.nextInt();
        int[] array = new int[arrayLength];
        fillArray(array);
        Numbers numbers = new Numbers(array);
        numbers.array = numbers.sort();
        System.out.print("Sorted array: ");
        for (int n : numbers.array) {
            System.out.printf(" %d ", n);
        }
        while (true) {
            try {
                System.out.print("\nEnter The Number You Want To Insert: ");
                int temp = input.nextInt();
                numbers.insert(temp);
                break;
            } catch (InputMismatchException e) {
                System.out.println("invalid Input ");
                input.next();

            }
        }
        for (int n : numbers.array) {
            System.out.printf(" %d ", n);
        }

    }

    

    static void fillArray(int[] array) {
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < array.length;) {
            int temp;
            try {
                System.out.printf("Enter A Positive Number[%d]: ", i);
                temp = input.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid Input! ");
                input.next();
                continue;
            }

            if (temp >= 0) {
                array[i] = temp;
                i++;
            } else
                System.out.println("Negative Numbers Are Not Allowed");
        }
        
    }

}

class Numbers {
    int[] array;

    Numbers(int[] array) {
        this.array = array;
    }

    int[] sort() {
        return sort(this.array);
    }

    int[] sort(int[] array) {
        int length = array.length;
        if (length == 1) {
            return array;
        }
        int[] array1 = Numbers.firstHalf(array);
        int[] array2 = Numbers.secondHalf(array);
        array1 = sort(array1);
        array2 = sort(array2);
        return (merge(array1, array2));

    }

    private int[] merge(int[] array1, int[] array2) {
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();
        for (int n : array1) {
            list1.add((Integer) n);
        }
        for (int n : array2) {
            list2.add((Integer) n);
        }
        while (!list1.isEmpty() & !list2.isEmpty()) {
            if (list1.get(0) <= list2.get(0)) {
                list3.add(list1.get(0));
                list1.remove(0);
            } else {
                list3.add(list2.get(0));
                list2.remove(0);
            }
        }
        list3.addAll(list1);
        list3.addAll(list2);

        return list3.stream().mapToInt(Integer::intValue).toArray();

    }

    private static int[] firstHalf(int[] srcArray) {
        int end = (int) srcArray.length / 2;
        int[] destArray = new int[srcArray.length / 2];
        System.arraycopy(srcArray, 0, destArray, 0, end);
        return destArray;
    }

    private static int[] secondHalf(int[] srcArray) {
        int start = (int) srcArray.length / 2;
        int[] destArray = new int[srcArray.length - start];
        System.arraycopy(srcArray, start, destArray, 0, destArray.length);
        return destArray;
    }

    void insert(int insertedNum) {
        ArrayList<Integer> list = new ArrayList<>();
        boolean inserted = false;
        for (int i = 0; i < this.array.length;) {
            if ((this.array[i] > insertedNum && !inserted)) {
                list.add(insertedNum);
                inserted = true;
            } else {
                list.add(this.array[i]);
                i++;
            }
        }
        if(!inserted)
            list.add(insertedNum);
        this.array = list.stream().mapToInt(Integer::intValue).toArray();
    }

}
