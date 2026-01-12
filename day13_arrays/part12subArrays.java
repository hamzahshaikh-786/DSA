public class part12subArrays {

    // func to print subArrays
    public static void printSubArrays(int arr[]){
        // og quest : print all subArrays --> 2  2,4  2,4,6 ...
        // extenxion of question : part 2 (total no. of subArrays)
        int totalSubArrays = 0;

        
        // extesion part 3 : 
        int maxSubArray = Integer.MIN_VALUE;
        int minSubArray = Integer.MAX_VALUE;

        // extesion 4 : print suBPairs too
        int maxSubArrayPairStart = -1;
        int maxSubArrayPairEnd = -1;
        
        for(int i=0; i<arr.length; i++){
            // int start = i
            for(int j=i; j<arr.length; j++){
                // int end = j
                // extenxion of question : part 3 (sum of digits of subArray)
                int sum = 0;
                for(int k=i; k<=j; k++){
                    sum += arr[k];                 //extension part : 3
                    System.out.print(arr[k]+" ");
                    // max_pair = max_pair + (arr[k]+" ");
                    // min_pair+=arr[k];
                }
                System.out.print(" (Sum : "+sum+" )");  //extension part : 3
                if (maxSubArray < sum) {
                    maxSubArray = sum;
                    maxSubArrayPairStart = i;
                    maxSubArrayPairEnd = j;
                } 
                if (minSubArray > sum) {
                    minSubArray = sum;
                }
                totalSubArrays++;  //extension part : 2
                System.out.println();
            }
            System.out.println();
        }
        // extension part : 2
        System.out.println("The total number of subArrays is : "+totalSubArrays);
        // extension : part 3
        
        // maximum subArray // min subArray
        System.out.println("max subArray : "+maxSubArray);
        System.out.println("min subArray : "+minSubArray);
        // (Extension Part 4 : by me ) maxSubArrayPair :
        for(int i=maxSubArrayPairStart; i<=maxSubArrayPairEnd; i++){
            System.out.print(arr[i]+" ");  //mistake : u printed arr[max..Start]
        }
    }                             
    
    public static void main(String[] args){
        int arr[] = {2, 4, 6, 8, 10};
        printSubArrays(arr);
    }
}
