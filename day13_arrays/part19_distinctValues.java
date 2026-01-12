import java.util.*;
import java.util.function.Function;

public class part19_distinctValues {

    // func to see whether array values are repeated or NOT!!
    public static boolean isRepeated(int numbers[]) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    // ALT OPTIMIZED WAY : func to see whether array values are repeated or NOT!!
    public static boolean isRepeatedOptimized(int numbers[]) {
        Set<Integer> s = new HashSet<>();

        // //1st approach :
        // for (int i = 0; i < numbers.length; i++) {
        // if (s.contains(numbers[i])) {
        // return true;
        // } else {
        // s.add(numbers[i]);
        // }
        // }

        // // alt 2nd shrtcut complex way :
        for (int num : numbers) {
            if (!s.add(num)) {
                return true;
            }
        }
        return false;
    }

    // q2 : rotate then pass to funs find element and return index !
    public static int rotateAndFindIndex(int arr[], int target) {
        // linear sercjh : o(n) (reqd : o(logn))
        // for (int i = 0; i < arr.length; i++) {
        //     if (arr[i] == target) {
        //         return i;
        //     }
        // }

        // modified binary serch :
        int start = 0;
        int end = arr.length -1;
        while(start <= end){
            int mid = (start+end) /2;
            if (arr[mid] == target){
                return mid;
            } 

            // if left part sorted :
            if (arr[start] <= arr[mid]) {
                if (target >= arr[start] && target < arr[mid]) {
                    end = mid-1;
                } else {
                    start = mid+1;
                }
            }

            // if right part is sorted :
            else {  // Mistake : dont use this --> if (arr[mid] < arr[end])
                if (target > arr[mid] && target <= arr[end]) {  
                    // striver used arr[mid] <= target (see "ORDER" and "=") !!
                    start = mid+1;
                } else {
                    end = mid-1;
                }
            }
        }

        return -1;
    }

    // q3 : func for search in sorted array (using reursion / apna clg) 
    public static int searchInSortedRotatedArray(int[] arr, int target, int si, int ei){  //modified bin serch (apna clg -> using recursion!)

        // biggest Mistake(mistk 1) : (bas Case)!
        if (si > ei) {
            return -1;
        }

        int mid = (si+ei)/2;

        if (arr[mid] == target) {
            return mid;
        }

        // left part is sorted :
        if (arr[si] <= arr[mid]) {
            if (arr[si] <= target && target <= arr[mid]) {
                // ei = mid-1;
                // big Mistake 2 : u forgot return !! 
                return searchInSortedRotatedArray(arr, target, si, mid-1);
            } else {
                // si = mid+1;
                return searchInSortedRotatedArray(arr, target, mid+1, ei);
            }
        } else {  //right part is 
            if (arr[mid] <= target && target <= arr[ei]) {
                // si = mid+1;
                return searchInSortedRotatedArray(arr, target, mid+1, ei);
            } else {
                // ei = mid-1;
                return searchInSortedRotatedArray(arr, target, si, mid-1);
            }
        }

        // return -1; //not reqd if u are using recursion!

        // Notes :: 
        // 1. always remember of "return" keyword uages while dealing with recursive functions
        // 2. Analogy : jo bbhi return me ghusega wo usko return kr dega, agar conditions false hone ki waje se ghus hi nhi paya to last me base case ke "-1" me to ghusega hi aur woi return pass hota hua main function tak ayga!!

        // extra : The answer travels upward through the call stack from base caes / return to "main"→ this is “bubbling up”.

        // Cons: (in Recursion)
// Function calls keep stacking → extra memory on call stack (O(log n) space).
// For very large arrays, recursion can hit "StackOverflowError" in Java.
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // q1 : is any element repeated ------------------------------------
        int numbers[] = { 1, 2, 3, 4, 786 };
        // System.out.println(isRepeated(numbers));
        // System.out.println(isRepeatedOptimized(numbers));

        // q2 : rotate then pass to funs find element and return index !------
        int arr1[] = {1, 2, 3, 4, 5, 6, 786, 788, 900};
        
        // roatting aftre takking i/p from user :
        int arr2[] = new int[arr1.length];
        System.out.println("Enter pivot index : ");
        int k = sc.nextInt();
        
        if (k >= 0 && k < arr2.length){ //MIstake 5:Valdiation of k to avoid error
            
            // filling second half of arr2, rotated array!
            int j=0;      //Mistake 1: j was reset everytime if u put it in loop! 
            for(int i=k; i<arr1.length; i++){
                arr2[j] = arr1[i];  //mitskae 2: ...=arr1[]; not arr2
            j++;
        }
        // filling first half of arr2, the rotated array
        // int j2=k+1;        //Mistake 3: no another j required!!
        for(int i=0; i<k; i++){
            arr2[j] = arr1[i];
            j++;
        }
        
    } else {
        System.out.println("Invalid pivot Index !!");
    }
    
    // mistake 4 : Dynmic target required (terminology : unknown )
    System.out.println("Enter target element : ");
    int target = sc.nextInt();
    System.out.println(rotateAndFindIndex(arr2, target));
    
    // Mistake 6 : u dont need to rotate the array !!
    // just binary serch, NOOOOOOO instead Modfied Binary serch !!
    
    // TC = o(n) bos of u rortating all elements (if asked this is the minimum possinle time complexity rquired)
    
    // then to for pivot 3 and target 786 , it should return :
    // arr2= {4, 5, 6, 786, 788, 900, 1, 2, 3,};
    // o/p : return 3
    
    int arr[] = {4, 5, 6, 786, 788, 900, 1, 2, 3,};
    System.out.println("Apna Clege (Using Recursion) : " + searchInSortedRotatedArray(arr, 786, 0, arr.length-1));
    
}
}
