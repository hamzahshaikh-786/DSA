public class part16_friendsPairing {

    // func for friends pairing 
    public static int friendsPairing(int n){
        // base case : 
        if ( n==1 || n==2 ) {
            return n;
        }

        // // kaam with recursive call : (2 choices) 
        // // 1. chooses to remian single
        // int single = friendsPairing(n-1);
        // // 2. chooses to pair
        // int pair = (n-1) * friendsPairing(n-2);
        
        // int totWays = single + pair;
        // return totWays;

        // alt shorter way (kaam and call) : 
        return friendsPairing(n-1) + (n-1)*friendsPairing(n-2);
    }

    public static void main(String[] args){
        System.out.println(friendsPairing(3));  //for n=3 --> o/p : 4
    }
}
