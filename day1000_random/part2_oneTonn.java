public class part2_oneTonn {
    // // func to print n to 1
    // public static void oneToN(int i, int n){
    //     // 1st step : Base case
    //     if (i == n) {
    //     System.out.println(i);
    //     return; //impp!!
    //     }
    //     // 2ns step : kaam
    //     System.out.print(i + " ");
    //     // 3rd ste : Recursive func call
    //     oneToN(i+1, n);
    // }

    // alternate way with one parameter
    public static void oneToN(int n){
        if (n == 1) {
            System.out.print(n + " ");
            return;
        }
        oneToN(n-1);
        System.out.print(n + " ");
    }
    
    public static void main(String[] args){
        // oneToN(1, 10);

        // with one parameter
        oneToN(10);
    }    
}
