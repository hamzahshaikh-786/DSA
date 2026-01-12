public class part12_optimizedPowerOfN {

    // fnc for optimized power of n
    public static int powerOfN_Optimized(int x, int n){
        // base case (mistake : u forgot) 
        if (n == 0) {
            return 1;
        }
        // n = n/2;  --> MISTAKE , instead do it directly in recursive call !!
        int half = powerOfN_Optimized(x, n/2);
        
        if (n % 2 == 0) {
            return half * half;
        } else {
            return x * half * half;
        }
    }

    public static void main(String[] args){
        System.out.println(powerOfN_Optimized(2, 10));
    }
}
