import java.util.Arrays;

public class part10_revAnArray {

    // func to reverse an array
    public static void revArray(int arr[]){
        int start = 0, end = arr.length-1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main (String[] args){
        int arr[] = {2, 4, 6, 8, 10, 12};

        // func call
        revArray(arr);

        // printing the array "arr"
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        // shrtcut ::
        System.out.println(Arrays.toString(arr));  //prints in list form!
    }
}
