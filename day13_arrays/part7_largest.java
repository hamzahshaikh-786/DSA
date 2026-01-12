public class part7_largest {

    public static int findLargest(int arr[]){
        int largest = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }
        return largest;
    }

    public static void main(String[] args){
        int arr[] = {2, 3, 7, 4, 9, 5};
        int largest = findLargest(arr);
        System.out.println("The largest elmnt is : "+largest);
    }    
}
