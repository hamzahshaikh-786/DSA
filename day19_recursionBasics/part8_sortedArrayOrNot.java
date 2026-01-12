public class part8_sortedArrayOrNot {

    // func to see wheterher sorted or not
    public static boolean isSorted(int arr[], int index){
        // Base Case
        if (index == arr.length-1) {
            return true;
        }

        if (arr[index] > arr[index+1]) {
            return false;
        }

        // recursive call
        return isSorted(arr, index+1);
    }

    public static void main(String[] args){
        int testArr[] = {1, 2, 3, 4, 5};
        System.out.println(isSorted(testArr, 0));
        
        int testArr2[] = {5, 4, 3, 2, 1};
        System.out.println(isSorted(testArr2, 0));
        
        int testArr3[] = {5, 1, 3, 2, 4};
        System.out.println(isSorted(testArr3, 0));
    }
}
