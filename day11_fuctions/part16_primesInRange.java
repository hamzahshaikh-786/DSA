    import java.util.Scanner;

    public class part16_primesInRange {

        // // func to find prime or not
        // public static void isPrime(int n) {
        //     String set = "";
        //     for (int i = 2; i <= n; i++) {
        //         boolean prime = true;
        //         if (i <= 1) {
        //             prime = false;
        //         } else if (i == 2) {
        //             prime = true;
        //         } else {
        //             for (int j = 2; j <= Math.sqrt(i); j++) {
        //                 if (i % j == 0) {
        //                     prime = false;
        //                     break;
        //                 }
        //             }
        //         }
        //         if (prime) {
        //             set += i+" ";
        //         }
        //     }
        //     System.out.println(set);

        // }

        // acc to apna clg
        // func to find prime or not
    public static boolean isPrime(int n){
        if (n==2) {
            return true;
        }
        if (n<=1 || n%2==0) {
            return false;
        }
        for(int i=2; i<=Math.sqrt(n); i++){
            if (n%i == 0) {
                return false;
            }
        }
        return true;
    }

    // func to find primes in range
    public static void primesInRange(int n){
        for(int i=2; i<=n; i++){
            if (isPrime(i)) {
                System.out.print(i+" ");
            }
        }
    }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter the number range to find total primes :");
            int n = sc.nextInt();

            primesInRange(n);
        }
    }
