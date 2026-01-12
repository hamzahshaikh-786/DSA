import java.util.*;
public class part14_primeUsingFunc {

    // func to find prime or not
    public static boolean isPrime(int n){
        if (n==2) {
            return true;
        }
        if (n<=1 || n%2==0) {
            return false;
        }
        for(int i=2; i<=n-1; i++){
            if (n%i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number to find prime or not!");
        int n = sc.nextInt();

        boolean result = isPrime(n);
        System.out.println(result);
    }
}
