public class day1001 {

    // Recursion
    // func to print nto1 :
    public static void nto1(int n){
        if (n == 1) {
            System.out.println(1);
            return;
        }
        System.out.println(n);
        nto1(n-1);
    }

    // func to print 1ToN
    public static void oneToN(int n){
        // bc : 
        if (n == 1) {
            System.out.println(1);
            return;
        }
        // recursive call : 
        oneToN(n-1);
        // kaam : 
        System.out.println(n);
    }
    
    // factorial rec func
    public static int fact(int n){
        if (n == 0 ) {
            return 1;
        }
        return n*fact(n-1);
    }

    // summ of n rec func : 
    public static int sumOfN(int n){
        if (n == 1) return 1;
        return n + sumOfN(n-1);
    }

    // func to print fibo series
    public static int fibo(int n){
        if (n == 0 || n == 1) {
            // System.out.println(n);
            return n;
        }
        return fibo(n-1)+fibo(n-2);

    }

    // recursive func for isSorted :
    public static boolean isSorted(int arr[], int i){
        // base case :
        if (i == arr.length-1) {// now on last element(no need to chk!)
            return true;
        }
        // int i=0;
        if (arr[i] > arr[i+1]) {
            return false;
        }
        return  isSorted(arr, i+1);
    } 

    // first occurrence
    public static int firstOccurrence(int arr[], int key, int i){
        if (i == arr.length) {
            return -1;
        }
        if (arr[i] == key) {
            return i;
        }
        return firstOccurrence(arr, key, i+1);
        // return -1;
    }

    // lastOccurrence 
    public static int lastOccurrence(int arr[], int key, int i){
        // base case : 
        if (i == arr.length) {
            return -1;
        }
        // in lastoccurerence first reusrive call : 
        int isFound = lastOccurrence(arr, key, i+1);
        if (isFound != -1) {
            return isFound;
        }
        // kaam
        if (arr[i] == key) {
            return i;
        }
        return isFound;
    }

    // x raise to n
    public static int xPowerN(int x, int n){
        if (n == 1) {
            return x;
        }
        return x * xPowerN(x, n-1);
    }

    // x raise to  optimized
    public static int xPowerNOptimized(int x, int n){
        if (n == 1) {
            return x;
        }
        int half = xPowerNOptimized(x, n/2);
        if( n%2==0){
            return half*half;
        } else{
            return half*half*x;
        }
    }
    
    public static void main(String[] args){
        // nto1(10);
        // oneToN(10);
        // System.out.println(fact(5));
        // System.out.println(sumOfN(5));

        // System.out.println(0);
        // System.out.println(1);
        // System.out.println(fibo(6));//n-2 since 2 terms alreafy printed
        
        int arr[] = {1, 2, 3, 5, 6};
        System.out.println(isSorted(arr, 0));

        // first occurrence:
        int arr1[] = {1, 2, 3, 4, 6, 7, 5, 8, 5};
        System.out.println(firstOccurrence(arr1, 5, 0));
        
        // last occurrence :
        System.out.println(lastOccurrence(arr1, 5, 0));

        // x raise to n
        System.out.println(xPowerN(2, 10));
        // optimized
        System.out.println(xPowerNOptimized(2, 10));




    }
    
}
