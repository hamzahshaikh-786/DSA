public class part9_binarySearch {

    // function for binary serch
    public static int binarySearch(int arr[], int key){
        int start = 0;
        int end = arr.length-1;
        while (start <= end) {
            int mid = (start + end)/2;
        if (arr[mid] == key) {
            return mid;
        } else if (key < arr[mid]) {
            end = mid-1;
        } else {
            start = mid+1;
        } 
        }
        return -1;
    }

    public static void main(String[] args){
        int arr[] = {3, 4, 5, 6, 8, 345, 547, 786, 876};
        int key = 786;
        int index = binarySearch(arr, key);
        if (index == -1) {
            System.out.println("ITEM NOT FOUND!");
        } else{
            System.out.println("Element found at index : "+index);
        }
    }
}
