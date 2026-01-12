public class part19_decToBin {

    // func to convert dec to binary
    // more efficient approach!!
    public static void decToBin(int n){
        String result = "";
        while (n>0) {
            int rem = n%2;
            result = rem + result; 
            n = n/2;
        }
        System.out.println(result);
        
        // reversing the string  --> Mistake : Don't do it!!
        // while (n>0) {
        //     int lastDigit = result%10;
        //     System.out.println(lastDigit);
        //     result=result/10;
        }

        // // Acc. to apna clg
        // public static void decToBin(int n){
        //     int pow = 0;
        //     int binNum = 0;
        //     while (n>0) {
        //         int rem = n%2;
        //         binNum = binNum + (rem * (int)Math.pow(10, pow));
        //         pow++;
        //         n=n/2;
        //     }
        //     System.out.println(binNum);
        // }

    public static void main(String[] args){
        decToBin(5);
    }
}
