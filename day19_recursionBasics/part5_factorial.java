public class part5_factorial {

    // func for fatorial of a number
    public static int factorial(int n){
        if (n == 0) {
            return 1;
        }
        return n * factorial(n-1);  // your way
        
        // apna cl way : 
        // int f_nm1 = factorial(n-1);
        // int fn = n * f_nm1;
        // return fn;
    }

    public static void main(String[] args){
        System.out.println(factorial(5));
    }
}
