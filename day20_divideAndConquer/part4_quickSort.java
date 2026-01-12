import java.util.*;

public class part4_quickSort {

    // fucn for quick sort :
    public static void quickSort(int[] arr, int si, int ei){
        // basecase ---------------------
        if (si >= ei) {
            return;
        }

        // kaam --------------------------------------
        // 1. find pivot : 
        int pivot = ei;

        // 2. partitions :
        int pidx = partition(arr, si, ei);

        // 3.1 leftPart :  (Inner call)  -----------------------------
        quickSort(arr, si, pidx-1);
        // 3.2 right part recursive call similar to left
        quickSort(arr, pidx+1, ei);  //mistake :+1


    }

    // fucntion for makin parttiitons : 
    public static int partition(int arr[], int si, int ei){
        int i = si-1;  //mistake not just "-1"
        int pivot = arr[ei];  //mistake not just '=ei'
        for(int j=si; j<ei; j++){  //mistake not  j=0 to <=arr.lenght-1 -> XX -. dont compare every element !!
            if (arr[j] < pivot) {  //alt : <= willl also work
                // 1. :
                i++;
                // 2. swap : 
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        // put pivot index at correct position: Mistake (forgot, after for loop !)
        // 1. :
        i++;
        // 2. swap :
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;
        return i;
    }

    public static void main(String[] args){
        int arr[] = {1,2, 4,6, 7, 84, 22, 46, 3,12 };
        quickSort(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr)); // mistake : sout it
    }
}
