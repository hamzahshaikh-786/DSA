public class part10_lastOccurrence {

    // func for lastOCcurrence
    public static int lastOCcurrence(int arr[], int key, int i){
        // MY APPROACH ::
        // base case
        if (i == -1) {
            return -1;
        }
        // kaam
        if(arr[i] == key){
            return i;
        }
        // recursie call
        return lastOCcurrence(arr, key, i-1);
    }   
    
    // apna clg approach
    public static int lastOCcurrence_ApnaClg(int arr[], int key, int i){
        // base case
        if (i == arr.length) {
            return -1;
        }
        // Recursive call (look frwrd first)
        int isFound = lastOCcurrence_ApnaClg(arr, key, i+1);
        if (isFound != -1) {
            return isFound;
        }
        // Kaam (check with self now)
        if (arr[i] == key) {
            return i;
        }
        return -1;
    }

    public static void main(String[] args){
        int testArr[] = {5, 12,3,4,6 ,7, 8,9 ,0, 6};
        System.out.println(lastOCcurrence(testArr, 5, testArr.length-1));

        // apna clg
        System.out.println(lastOCcurrence_ApnaClg(testArr, 5, 0));
    }
}
