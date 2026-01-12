public class part2_nTo1 {

    // func to print n to 1
    public static void nTo1(int n){
        // 1st step : Base case
        if (n == 1) {
        System.out.println(1);
        return; //impp!!
        }
        // 2ns step : kaam
        System.out.print(n + " ");
        // 3rd step : Recursive func call
        nTo1(n-1);
    }
    
    public static void main(String[] args){
        nTo1(10);
    }    
}
