public class part7_fibonacciSeries {

    // Your way : 
    // fnnc to print fibo series
    public static void fibo(int x, int y, int n, int count){
        // int count = 2; --> everytime reset to 2, take as parameter
        // Base case : 
        if (count == n) {
            return;
        }
        int sum = x+y;
        System.out.print(sum + " ");
        // x = y;
        // y = sum;
        fibo(y, sum, n, count+1);
    }

    // apna clg way : 
    // fucn for fibo series
    public static int fibo_apnaClg(int n){
        if (n == 0 || n == 1) {
            return n;
        }
        int nm1 = fibo_apnaClg(n-1);
        int nm2 = fibo_apnaClg(n-2);
        return fibo_apnaClg(n-1) + fibo_apnaClg(n-2);
    }

    public static void main(String[] args){
        // Your way : O(n), spc compl --> O(n)
        System.out.print(0 + " ");
        System.out.print(1 + " ");
        fibo(0, 1, 9, 2);

        System.out.println();

        // apna clg way : O(2^n), space compl : O(n)/call
        for(int i=0; i<=7; i++){
            System.out.println(fibo_apnaClg(i));
        }

        // using for loop --> O(n) also space complexity O(1)
    }
}
