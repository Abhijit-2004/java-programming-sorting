/*  / bubble sort

public class Main {
    public static void bubble(int arr[]) {

        for (int turn= 0 ;turn<= arr.length-2 ;turn++ ){
            for (int j = 0 ; j<= arr.length-2-turn ; j++){
                if (arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }


    }

    public static void printarr(int arr[]) {
        for (int i = 0 ; i<= arr.length-1 ;i++){
            System.out.print(arr[i]+" ");
        }

    }

    public static void main(String[] args) {
        int arr[]={2,12,11,45,33,11,77,88,22};
        bubble(arr);
        printarr(arr);
    }
}

 */

//selection sort
/*
public class Main {
    public static void selection(int arr[]) {

        for (int i= 0 ;i<= arr.length-2 ;i++ ){
            int minPos = i;
            for (int j = i+1 ; j<= arr.length-2 ; j++){
                if (arr[minPos]>arr[j]){
                 minPos = j;
                }
            }
            int temp = arr[minPos];
            arr[minPos]= arr[i];
            arr[i]=temp;
        }


    }

    public static void printarr(int arr[]) {
        for (int i = 0 ; i<= arr.length-1 ;i++){
            System.out.print(arr[i]+" ");
        }

    }

    public static void main(String[] args) {
        int arr[]={2,12,11,45,33,79,88,22};
        selection(arr);
        printarr(arr);
    }
}

 */

//insertion sort
/*
public class Main {
    public static void insertionsort(int arr[]) {
        for (int i = 1; i <= arr.length - 1; i++) {
            int curr = arr[i];
            int prev = i - 1;
            while (prev >= 0 && arr[prev] > curr) {
                arr[prev + 1] = arr[prev];
                prev--;
            }
            arr[prev + 1] = curr;
        }


    }
    public static void printarr(int arr[]) {
        for (int i = 0 ; i<= arr.length-1 ;i++){
            System.out.print(arr[i]+" ");
        }

    }
    public static void main(String[] args) {
        int arr[]={2,12,11,45,33,792,2,23,4,5,7,66,67,6,5};
        insertionsort(arr);
        printarr(arr);
    }
}


 */

// inbuilt sort

//sorting
/*
import java.util.Arrays;

public class Main {
    public static void printarr(int arr[]) {
        for (int i = 0 ; i<= arr.length-1 ;i++){
            System.out.println(arr[i]+"");
        }
    }

    public static void main(String[] args) {
        int arr[]= {22,11,33,12,34,112,14,123,76};
        Arrays.sort(arr);
        Arrays.sort(arr ,0 ,2);
        printarr(arr);
    }
}

 */

/*

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class Main {
    public static void printarr(Integer arr[]) {
        for (int i = 0 ; i<= arr.length-1 ;i++){
            System.out.println(arr[i]+"");
        }
    }

    public static void main(String[] args) {
        Integer arr[]= {22,11,33,12,34,112,14,123,76};
    Arrays.sort(arr , Collections.reverseOrder());
        printarr(arr);
    }
}



 */

//bubble sort
public class Main {
    public static void bubblesort(int numbers[]) {
        for (int turns = 0 ; turns<=numbers.length-2 ; turns++)
        {
            for (int j = 0 ; j<= numbers.length-2-turns ; j++){
                if(numbers[j]>numbers[j+1]){
                    int temp = numbers[j];
                    numbers[j]=numbers[j+1];
                    numbers[j+1] =temp;

                }
            }
        }
    }

    public static void selectionsort(int numbers[]) {
        for (int i = 0 ; i<= numbers.length-2 ;i++){
            int minPos = i;
            for(int j = i+1 ; j<= numbers.length-1 ;j++){
                if (numbers[minPos] >numbers[j] ){
                    minPos = j;
                }
            }
            int temp = numbers[minPos];
            numbers[minPos]= numbers[i];
            numbers[i]=temp;
        }

    }

    public static void printarr(int numbers[]) {
        for (int i = 0 ; i<=numbers.length-1 ; i++){
            System.out.println(numbers[i]+"");
        }
    }

    public static void insertionsort(int numbers[]) {
        for (int i = 1 ; i<= numbers.length-1 ; i++){
            int curr = numbers[i];
            int prev = i-1;

            while(prev >= 0 && numbers[prev]>curr){
                numbers[prev+1] =numbers[prev];
                prev --;
            }
            numbers[prev+1]=curr;
        }

    }

    public static void main(String[] args) {
        int numbers[]={12,23,43,11,233,11};
        insertionsort(numbers);
        printarr(numbers);
    }
}
