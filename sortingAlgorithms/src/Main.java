import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static ArrayList<Integer> globalArray = new ArrayList<>();

    public static void main(String[] args){
        Integer[] array = {7,4,2,6,12,43,54,56,75,34,32};
        quickSort(array);
        for(Integer num: globalArray){
            System.out.println(num);
        }
    }

    public static Integer[] mergeRecursion(Integer[] array){
        if(array.length <= 1){
            return array;
        }
        Integer[] firstHalf = mergeRecursion(Arrays.copyOfRange(array,0,array.length/2));
        Integer[] secondHalf = mergeRecursion(Arrays.copyOfRange(array, array.length/2, array.length));
        return merge(firstHalf, secondHalf);
        
    }


    public static Integer[] merge(Integer[] a, Integer[] b){

        ArrayList<Integer> firstArray = new ArrayList<>(Arrays.asList(a));
        ArrayList<Integer> secondArray = new ArrayList<>(Arrays.asList(b));
        ArrayList<Integer> result = new ArrayList<>();

        while(!firstArray.isEmpty() || !secondArray.isEmpty()){
            if(secondArray.isEmpty()){
                result.add(firstArray.get(0));
                firstArray.remove(0);
            }
            else if(firstArray.isEmpty()){
                result.add(secondArray.get(0));
                secondArray.remove(0);
            }
            else if(firstArray.get(0) <= secondArray.get(0)){
                result.add(firstArray.get(0));
                firstArray.remove(0);
            }
            else if(secondArray.get(0) < firstArray.get(0)){
                result.add(secondArray.get(0));
                secondArray.remove(0);
            }
        }
        return result.toArray(new Integer[result.size()]);


    }
    public static void quickSort(Integer[] array){
        if(array.length == 0){
            return;
        }
        Integer partitioner = array[0];
        ArrayList<Integer> lowerHalf = new ArrayList<>();
        ArrayList<Integer> upperHalf = new ArrayList<>();
        for(Integer number: array){
            if(number < partitioner){
                lowerHalf.add(number);
            }
            else if(number > partitioner){
                upperHalf.add(number);
            }
        }
        quickSort(lowerHalf.toArray(new Integer[lowerHalf.size()]));
        globalArray.add(partitioner);
        quickSort(upperHalf.toArray(new Integer[upperHalf.size()]));
        
    }

}
