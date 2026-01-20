import java.util.Arrays;

public class RecursiveBubbleSortAlgorithm {

    public static String[] validArray(String[] array){
        String[] newArray = new String[array.length];
        int c = 0;
        for (int i = 0; i < array.length; i++) {
            if(!array[i].contains("*")){
                newArray[c] = array[i];
                c++;
            }
        }
        return newArray;
    }

    public static void validBooks(String[] array){
        String[] newArray = validArray(array);

        for (int i = 0; i < array.length; i++) {
            System.out.println(newArray[i]);
        }

        recursiveBubbleSort(newArray, newArray.length);
        System.out.println(Arrays.toString(newArray));
    }

    public static void recursiveBubbleSort(String[] arr, int i){
        //String temp = "";
        if(i == 0) {
            return;
        }
        String temp;
        for (int j = 0; j < i-1; j++) {
            if(arr[j+1] == null) break;
            if(arr[j].compareTo(arr[j+1]) > 0){
                temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
            }
        }

        recursiveBubbleSort(arr, i-1);
    }

    public static void main(String[] args) {
        String[] array = new String[] {
                "Harry Potter",
                "L*rd of the Rings",
                "Clean Code",
                "The Gr*at Gatsby",
                "P*wer of Now",
                "1984",
                "Atomic Habits",
        };

        String[] newArray = validArray(array);
        //recursiveBubbleSort(newArray, 0);
        validBooks(array);
        //System.out.println(array);
    }
}
