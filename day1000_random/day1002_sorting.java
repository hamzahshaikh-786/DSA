import java.util.Arrays;

public class day1002_sorting {

    // insertion sort :
    public static void insertionSort(int arr[]){
        for (int i=1; i<arr.length; i++){
            int curr = arr[i];
            int pre = i-1;
            // finding correct poosition
            while (pre >= 0 && arr[pre]>curr) {
                arr[pre+1] = arr[pre];
                pre--;
            }
            // insert
            arr[pre+1] = curr;
        }
        System.out.println(Arrays.toString(arr));
    }
    
    public static void main(String[] args){
        int arr[] = {5, 4, 1, 3, 2};
        int arr2[] = {1, 2, 3, 4,5 };
        insertionSort(arr);
    }
}
