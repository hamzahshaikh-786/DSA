// package day22_backTracking;

import java.lang.reflect.Array;
import java.util.Arrays;

public class part3_arrayBackTracking {

    // fucn for backTracking on Array :
    public static void changeArray(int arr[], int i, int value) {
        // base case
        if (i == arr.length) {
            System.out.println(Arrays.toString(arr)); // Mistake : u need to "sout" it too!
            return;
        }

        // kaam (recusrive fucn etc)
        arr[i] = value;
        changeArray(arr, i + 1, value + 1);
        arr[i] -= 2;
    }

    public static void main(String[] args) {
        int arr[] = new int[5];
        changeArray(arr, 0, 1);
        System.out.println(Arrays.toString(arr));
        // op :
        // [1, 2, 3, 4, 5]
        // [-1, 0, 1, 2, 3]
    }

}