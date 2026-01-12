public class part4_passingArrArgument {

    // func to update arr (func defn)
    // remmeber : array in java wroks on CALL BY REFERENCE!!
    public static void updateArr(int marks[]){
        // updating all values using for loop
        for(int i=0; i<marks.length; i++){
            marks[i] = marks[i] + 1;
        } 
    }

    public static void main (String[] args){
        // defined a static array (without inputs)
        int arr[] = {5, 10, 15, 785};
        // func call for updating array "arr"
        updateArr(arr);

        // printing the whole array using loops
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
