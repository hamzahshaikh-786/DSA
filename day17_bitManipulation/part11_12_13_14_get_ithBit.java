public class part11_12_13_14_get_ithBit {

    // func to get ith bit
    public static int get_ithBit(int n, int i){
        int bitmask = 1<<i;
        if ((n & bitmask) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    // func to set ith bit
    public static int set_ithBit(int n, int i){
        int bitmask = 1<<i;
        return n | bitmask;
    }

    // func to clear ith bit
    public static int clear_ithBit(int n, int i){
        int bitMask = ~(1<<i);
        return n & bitMask;
    }

    // func to update ith bit
    public static int update_ithBit(int n, int i, int newBit){
        //  "newBit" is the "goalBit" after chnging!
        // so if newBit is 0; it is telling us to clearBit
        
        // // 1st Approach : 
        // if (newBit == 0){
        //     return clear_ithBit(n, i);
        // } else {
        //     return set_ithBit(n, i);
        // }

        // 2nd Approach : (Without using directly clear/setBit)
        // (Deeper bit Manipulaton!)
        n = clear_ithBit(n, i);
        int bitMask = newBit << i;
        return n | bitMask;
    }

    // func to clear i bits 
    public static int clearIBits(int n, int i){
        int bitMask = ~0 << i;
        return n & bitMask;
    }

    // func to clear bits in range
    public static int clearBitsInRange(int n, int i, int j){
        int a = (~0) << j+1;
        int b = (1 << i) - 1;
        int bitMask = a | b; 
        return n & bitMask;
    }
    
    public static void main (String[] args){
        // System.out.println(get_ithBit(10, 2));
        // System.out.println(set_ithBit(10, 2));
        // System.out.println(clear_ithBit(10, 1));             // o/p : 8
        // System.out.println(update_ithBit(10, 3, 0));         // o/p : 2
        // System.out.println(clearIBits(10, 3));               // o/p : 8 
        // System.out.println(clearBitsInRange(10, 2, 4));   // o/p : 2
        
    }
}
