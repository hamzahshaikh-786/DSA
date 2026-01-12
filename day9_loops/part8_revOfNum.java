public class part8_revOfNum {
    public static void main(String[] args){
        int n = 170404;

        // while(n > 0){
        //     int lastDigit = n % 10;
        //     System.out.print(lastDigit);
        //     n/=10; 
        // }

        // part: 9
        // // 2nd approach (apna clg approach)
        // int  revNum = 0;
        // while (n > 0) {
        //     int lastDig = n%10;
        //     revNum = (revNum*10)+lastDig;
        //     n /= 10;
        // }
        // System.out.println(revNum);

        // 3rd approach (my approach : use strings to save itt!!)
        String revNum1 = "";
        while (n > 0) {
            int lastDig = n%10;
            revNum1 += lastDig;
            n /= 10;
        }
        System.out.println("revNum1 : "+revNum1);
            
    }

}
