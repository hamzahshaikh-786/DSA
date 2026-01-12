public class part11_ps {

    // func for bubbleSort
    public static void bubbleSort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) { // MISTAKE : u forgot "-i"
                if (arr[j] < arr[j + 1]) { // just inverted this for DESCENDING order!
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
            // MISTAKE : u forgot optimization (using noOfSwaps variable)
        }
    }

    // func for selelctionSort
    public static void selectionSort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minPos = i; // see carefully!
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[minPos] < arr[j]) {
                    minPos = j; // see carefully!
                }
            }
            // swap {just once!!}
            int temp = arr[minPos];
            arr[minPos] = arr[i]; // "i", not j !!
            arr[i] = temp;
        }
    }

    // func for insertion sort
    public static void insertionSort(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            int curr = arr[i];
            int pre = i - 1;
            // finding right place for the ith element
            while (pre >= 0 && arr[pre] < curr) {
                arr[pre + 1] = arr[pre];
                pre--;
            }

            // placing the curr at the position found above
            arr[pre + 1] = curr;
        }
    }

    // func for countingSort
    public static void countingSort(int arr[]) {
        // gettng the largest element - for range of counting array!
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            largest = Math.max(largest, arr[i]);
        }

        // creating a counting array - for storing frequency!
        int count[] = new int[largest + 1]; // +1 since 0 indexed!
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }

        // sorting the array - traversing the COUNTING ARRAY, not og array!
        int j = 0;
        for (int i = count.length - 1; i >= 0; i--) {// inverted init and cond for desc ord
            while (count[i] > 0) {
                arr[j] = i; // MISTAKE : u wrote "count"[j]
                j++;
                count[i]--;
            }
        }
    }

    // func to print array
    public static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        int arr[] = { 3, 6, 2, 1, 8, 7, 4, 5, 3, 1 };

        // bubbleSort(arr);
        // selectionSort(arr);
        // insertionSort(arr);
        countingSort(arr); // Done ALL !!
        printArray(arr);

    }
}
