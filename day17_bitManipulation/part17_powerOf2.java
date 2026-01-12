public class part17_powerOf2 {

    // func to know whether power of 2!?
    public static boolean isPowerOf2(int n){
        return (n&n-1) == 0;
    }

    public static void main(String[] args){
        System.out.println(isPowerOf2(16));
    }
}
