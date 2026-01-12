import java.util.Arrays;
// import java.util.*;
import java.util.Collection;
import java.util.Collections;

public class part3_bubbleSort {
    
    // func for bubble sort
    public static void bubbleSort(int numbers[]){
        for(int i=0; i<numbers.length-1; i++){
            int swap = 0;    // created for optimization (make in inner loop!! )
            for(int j=0; j<numbers.length-1-i; j++){
                if (numbers[j] > numbers[j+1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j+1];
                    numbers[j+1] = temp;
                    swap++;  //optimization
                }
            }
            //optimization
            System.out.println("no of swaps in each iteration : "+swap);
            if (swap == 0) {
                break;
            }
        }
        // in main use another func to print!!
        // Or
        // System.out.println(Arrays.toString(numbers)));

    }

    // func to print selection sort
    public static void selectionSort(int numbers[]){
        for(int i=0; i<numbers.length-1; i++){
            int minPos = i;  //IMppppp !!!
            for(int j=i+1; j<numbers.length; j++){
                if (numbers[minPos] > numbers[j]) {
                    minPos = j;
                }
            } 
            // swap just Oncee!!!
            int temp = numbers[minPos];
            numbers[minPos] = numbers[i];
            numbers[i] = temp;
        }
    }
    
    // func for insertion sorts[]
    public static void insertionSort(int arr[]){
        for(int i=1; i<arr.length; i++){  //Mistake : i=1(not 0);& not .length"-1"
            int curr = arr[i];
            int pre = i-1;
            // finding out the correct position by moving other elements
            while (pre >= 0 && arr[pre] > curr) {
                arr[pre+1] = arr[pre];
                pre--;
            }
            // inserting the curr element
            arr[pre+1] = curr;
        }
    }

    // no func for inbuilt sort

    // function for countingSort
    public static void countingSort(int arr[]){
        // getting largest elemnet - for finding count array length
        int largest = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            largest = Math.max(largest, arr[i]);
        }

        // loop for creating count array
        int count[] = new int[largest+1]; // +1 since index strts from 0
        for(int i=0; i<arr.length; i++){
            count[arr[i]]++;
        }

        // sorting - traversing on count array(not og array!)
        int j=0;
        for(int i=0; i<count.length; i++){
            while (count[i] > 0) {
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    // func to print
    public static void printArray(int numbers[]){
        for(int i=0; i<numbers.length; i++){
            System.out.print(numbers[i]+" ");
        }
    }    

    // func to print ( made just for collections usage)
    public static void printArray(Integer numbers[]){  // function overloading
        for(int i=0; i<numbers.length; i++){
            System.out.print(numbers[i]+" ");
        }
    }    

    public static void main(String[] args){
        int numbers[] = {5, 4, 2, 1, 3};
        // bubbleSort(numbers);
        selectionSort(numbers);
        // insertionSort(numbers);
        
        // --> inbuilt functions
        // Arrays.sort(numbers);
        // Arrays.sort(numbers, 0, 3);
        
        //--> reverse order using collections
        Integer numbers1[] = {5, 2, 4, 1, 3};  //Integer !! not int
        // Arrays.sort(numbers1, Collections.reverseOrder());
        // Arrays.sort(numbers1, 0, 3, Collections.reverseOrder());
        // printArray(numbers1);

        // countingSort(numbers);  //args is NOT numbers"1" !!
        printArray(numbers);

    }
}
