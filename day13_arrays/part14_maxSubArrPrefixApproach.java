public class part14_maxSubArrPrefixApproach {

    public static void printMaxSubArray(int numbers[]){
        int prefix[] = new int[numbers.length];
        prefix[0] = numbers[0];
        for(int i=1; i<prefix.length; i++){
            prefix[i] = prefix[i-1] + numbers[i];
        }

        int currSum = 0;
        int max_sum = Integer.MIN_VALUE;
        // int min_sum = Integer.MAX_VALUE; --> not reqd in this prblm
        for(int i=0; i<numbers.length; i++){
            int start = i;
            for(int j=i; j<numbers.length; j++){
                int end = j;
                // brute forces's 3rd for loop is eliminated
                currSum = (start == 0) ? prefix[end] : prefix[end] - prefix[start -1];
            }
            if (max_sum < currSum) {
                max_sum = currSum;
            }
        }
        System.out.println("the max sub array sum is : "+max_sum);
    }


    public static void main(String[] args){
        int numbers[] = {1, -2, 6, -1, 3};
        printMaxSubArray(numbers);

    }
}
