import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;


public class day1000 {

    // func for binary serch : 
    public static int binarySearch5(int arr[], int key){
        int start = 0;
        int end = arr.length-1;
        int mid ;
        while (start <= end) {
            mid = (start+end)/2;
            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] > key) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }

    // func for reversing the array
    public static void revArr(int arr[]){
        int start = 0;
        int end = arr.length-1;
        while (start < end) {
            // swapping :
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start ++;
            end--;
        }
        System.out.println(Arrays.toString(arr));
    }

    // func for pairs in an array
    public static void pairsInAnArray2(int arr[]){
        for(int i=0; i<arr.length-1; i++){
            for(int j=i+1; j<arr.length; j++){
                System.out.print("("+arr[i]+","+arr[j]+")");
            }
            System.out.println();
        }
    }

//func for printing subarrays in an array
    public static void subArrays(int arr[]){
        // exytension part 2 : 
        int tp =0;

        // extesion part 3 : 
        int maxSubArray = Integer.MIN_VALUE;
        int minSubArray = Integer.MAX_VALUE;

        // extesion 4 : print suBPairs too
        int maxSubArrayPairStart = -1;
        int maxSubArrayPairEnd = -1;
        
        for(int i=0; i<arr.length; i++){
            for(int j=i; j<arr.length; j++){
                int sum=0;
                for(int k=i; k<=j; k++){
                    System.out.print(arr[k]+" ");
                    sum+=arr[k];
                }
                System.out.print("--> sum : "+sum);
                if (maxSubArray < sum) {
                    maxSubArray = sum;
                    maxSubArrayPairStart = i;
                    maxSubArrayPairEnd = j;
                } 
                if (minSubArray > sum) {
                    minSubArray = sum;
                }
                tp++;
                System.out.println();
            }
            System.out.println();
        }
        // total no of subArrays
        System.out.println(tp);
        // maximum subArray // min subArray
        System.out.println("max subArray : "+maxSubArray);
        System.out.println("min subArray : "+minSubArray);
        // (Extension Part 4 : by me ) maxSubArrayPair :
        for(int i=maxSubArrayPairStart; i<=maxSubArrayPairEnd; i++){
            System.out.print(arr[i]+" ");  //mistake : u printed arr[max..Start]
        }
    }

    
    // func for max sub array (Prefix Approach): 
    public static void maxSubArrPrefixApproach(int numbers[]){
        // making prefix array : 
        int prefix[] = new int[numbers.length];
        prefix[0] = numbers[0];       //mistake : u wrote vidceVersa
        for(int i=1; i<prefix.length; i++){
            prefix[i] = prefix[i-1] + numbers[i];
        }
        // calculating max subArray :
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        for(int i=0; i<prefix.length; i++){
            for(int j=i; j<prefix.length; j++){//mistake : not "j=i+1"
            // OTHERWISE U'LL LEAVE FIRST ELEMENT WHICH IS ITSELF A SUBARRAY!
                currSum = (i==0)? prefix[j] : prefix[j] - prefix[i-1];
                if (maxSum < currSum) {
                    maxSum = currSum;
                }
            }
        }
        System.out.println("Max Sum : "+maxSum);
    }

    // kadanes alogrithm :
    public static void kadanesMaxSubArray2(int arr[]){
        int cs = 0;
        int ms = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            // cs += arr[i];
            // if (cs < 0) {
            //     cs = 0;
            // }
            cs = Math.max(arr[i], cs+arr[i]);  //extend it or make a new strt!
            ms = Math.max(cs, ms);
        }
        System.out.println("Maximum subArray sum is : "+ms);
    }

    // trapped water function :
    public static void trappedWater(int height[]){
        // edge cases : 
        if (height == null || height.length < 3) {
            System.out.println(0);
            return;
        }

        // left auxililary array
        int leftMaxBound[] = new int [height.length];  
        leftMaxBound[0] = height[0];
        for(int i=1; i<leftMaxBound.length; i++){
            leftMaxBound[i] = Math.max(leftMaxBound[i-1], height[i]);
        }

        // right max boundary auxiliary array :
        int rightMaxBound[] = new int [height.length];
        rightMaxBound[rightMaxBound.length-1] = height[height.length-1];
        for(int i=height.length-2; i>=0; i--){
            rightMaxBound[i] = Math.max(height[i], rightMaxBound[i+1]);
        }

        // calulating trapped water 
        int waterLevel;
        int trappedWater = 0;
        for(int i=0; i<height.length; i++){
            waterLevel = Math.min(leftMaxBound[i], rightMaxBound[i]);
            trappedWater += (waterLevel - height[i])*1;
        }   
        System.out.println(trappedWater);
        
    }
    
    // func for selling and buying stocks
    public static int sellingBuyingStocks(int arr[]){
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for(int i=0; i<arr.length; i++){
            // buyPrice = Math.min(buyPrice, arr[i]);
            if (buyPrice < arr[i]) {
                int profit = arr[i] - buyPrice;
                maxProfit = Math.max(maxProfit, profit);
            } else {
                buyPrice = arr[i];
            }
        } 
        return maxProfit;
    }
    
    public static void main(String[] args) {
        // binary serch
        int arr0[] = {1, 2,3 ,4 , 5, 784, 786, 900};
        // System.out.println(binarySearch5(arr0, 786)); 

        // reverse an array : 
        // revArr(arr0);

        // pairs in an array
        int arr[] = {2, -3, 4, -1, -2 , 1 , 5, -3};
        // pairsInAnArray2(arr);
        
        // subArrays(arr);                              
        // maxSubArrPrefixApproach(arr);
        // kadanesMaxSubArray2(arr);

        // trapped rain water
        int arr3[] = {4, 2, 0, 6, 3, 2, 5};
        trappedWater(arr3);

        // 
        int prices[] = {7, 1, 5, 3, 6, 4};
        System.out.println(sellingBuyingStocks(prices));


    }

}