public class part2_mergeSort {

    // func for printing array :
    public static void printArray(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }

    // func for Merge Sort :
    public static void mergeSort(int arr[], int si, int ei){
        // Bigegst Miskatke: forgot Base Case !!(also eror was shoing on line 18)
        if (si >= ei) {
            return;
        }

        // int start = 0;
        // int end = arr.length-1;

        // divide
        int mid = (si+ei)/2;
        // left half sort
        mergeSort(arr, si, mid);
        // right half sort
        mergeSort(arr, mid+1, ei);
        // merge
        merge(arr, si, mid, ei);
    }

    public static void merge(int arr[], int si, int mid, int ei){
        int temp[] = new int[ei-si+1]; 
        int i=si;  //iterator for first half
        int j=mid+1; //iterator for second half
        int k=0;  //iterator for tempoarry array

        // compare two halfs and store in temp array accordingly!
        while (i <= mid && j <= ei) {
            if (arr[i] < arr[j]) {
                temp[k] = arr[i];
                i++;  //move pointer to next ELEMENT
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }  //Mistake 3 : logic for leftOver elements should be outside this loop!!

            // if there are elements left in left or right array parts
            // left half
            while (i <= mid) {
                temp[k++] = arr[i++];
            }
            // right half
            while (j <= ei) {
                temp[k++] = arr[j++];
            }

            // override to og array
            for(k=0, i=si; k<temp.length; k++, i++){ //Mistake 2 : i=si ;not i=0
                arr[i] = temp[k];
            }
    }

    public static void main(String[] args) {
        int arr[] = {6, 3, 9, 5, 2, 8};
        mergeSort(arr, 0, arr.length-1);
        printArray(arr);
    }    

    // logn < logn * logn < n * logn 
}
