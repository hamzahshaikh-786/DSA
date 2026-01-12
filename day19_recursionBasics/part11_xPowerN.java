    public class part11_xPowerN {

        // func for x^n
        public static int xPowerN(int x, int n){
            // base case
            if (n == 0) {  //mistake : forgot base case !
                return 1;
            }
            // kaam and recursive call
            return x * xPowerN(x, n-1);
        }
        
        public static void main(String[] args){
            // mistake : func tht return should be used in souts !!
            System.out.println(xPowerN(2, 10));
        }
    }
