public class part9_firstOccurrence {

    // func to get the first occurrence
    public static int firstOccurrence(int arr[], int key, int i){
        if (i == arr.length) {
            return -1;
        }
        if (arr[i] == key) {
            return i;
        }
        return firstOccurrence(arr, key, i+1);
    }


    public static void main(String[] args){
        int testArr[] = {1, 2, 3, 4, 6, 7, 4, 3, 6, 8, 5};
        System.out.println(firstOccurrence(testArr, 5, 0));
    } 
}
 