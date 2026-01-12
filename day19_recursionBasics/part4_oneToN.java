public class part4_oneToN {

// func to print 1ToN
    public static void oneToN(int n){
        // bc : 
        if (n == 1) {
            System.out.println(1);
            return;
        }
        // recursive call : 
        oneToN(n-1);
        // kaam : 
        System.out.println(n);
    }

    public static void main(String[] args){
        oneToN(10);
    }
    
}
