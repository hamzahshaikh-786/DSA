import java.util.Arrays;

// (pt not in quest) Lexicographical = “dictionary order” or alphabetical order.
// Ignore case 
// (TIP) use compareToignore...


public class part9_assignmentQuest {

    // func for sorting strings (using merge sort):
    public static void mergeSortStrings(String[] arr, int si, int ei){
        // bigges mistake : forgot base case 
        if (si >= ei) {
            return;
        }
        
        // kaam (divide / conquer) ::
        int mid = (si+ei)/2;
        // merge sort for left :
        mergeSortStrings(arr, si, mid);
        // merge sort for left :
        mergeSortStrings(arr, mid+1, ei);
        //assumed --> abv will give sorted array back

        // now merge
        mergeStrings(arr, si, mid, ei);
        
    }

    // func for merging :
    public static void mergeStrings(String[] arr, int si, int mid, int ei){
        String temp[] = new String[ei-si+1];
        int i = si;
        int j = mid+1;
        int k = 0;

        while (i <= mid && j <= ei) {
            if (arr[i].compareToIgnoreCase(arr[j]) < 0 || arr[i].compareToIgnoreCase(arr[j]) == 0) {  // impp!!!! "cpmareTo..."
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        // left part left over
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        // right part left over
        while (j <= ei) {
            temp[k++] = arr[j++];
        }

        // overRide og array :
        for(k=0, i=si; k<temp.length; k++, i++){
            arr[i] = temp[k];
        }

    }
    
    public static void main(String [] args){
        String arr[] = {"sun", "earth", "mars", "mercury"};
        mergeSortStrings(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}
