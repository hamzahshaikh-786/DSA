public class day1004 {

    // func to print array
    public static void printArr(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }

    // fnc for merge sort :
    public static void mergeSort(int[] arr, int si, int ei){
        // mistake forgot base case !
        if (si >= ei) {  //Doubt why "=" !?? wont it leave any elmnt !? - noo!
            return;
        }

        // 1. "divide" :
        // int start = 0;
        // int end = arr.length-1;
        int mid = (si+ei)/2;
        mergeSort(arr, si, mid);  //for left half
        mergeSort(arr, mid+1, ei);  //for right half

        // merge ("2. conquer" will aslo be done in this only wehile merging!!)
        merge(arr, si, mid, ei);
        
    }
    
    public static void merge(int[] arr, int si, int mid, int ei){ 
        int i=si;
        int j=mid+1;
        int k=0;

        int temp[] = new int[ei-si+1]; 
        while (i<=mid && j <= ei) {
             if (arr[j] > arr[i]) {
            temp[k] = arr[i]; 
            i++;
         } else {
            temp[k] = arr[j];
            j++;
         }
         k++;
        }

        // for remaining left part emnts if there!!
        while (i<=mid) {
            temp[k++] = arr[i++];
        }
        
        
        // for remaining right part emnts if there!!
        while (j<=ei) {
            temp[k++] = arr[j++];
        }

        // now temp is having sorted array -> overRide it on og array !!
        for(k=0, i=si; k<temp.length; k++, i++){
            arr[i] = temp[k];
            // k++;  //  BIg mistake !!
        }

    }

    public static void main(String[] args) {
        int arr[] = {1,3, 5, 6,8, 4, 2,1};
        mergeSort(arr, 0, arr.length-1);
        printArr(arr);
    }
}
