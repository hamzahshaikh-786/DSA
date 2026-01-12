import java.util.Scanner;

public class part18_binToDec {

    // func to convert bin to decimal
    public static void binToDec(int n) {
        int pow = 0;
        int dec = 0;
        while (n > 0) {
            int lastDigit = n % 10;  // get the last digit
            dec += lastDigit * Math.pow(2, pow); // MAIN LOGIC
            pow++;                 //u forgot
            n = n / 10;             // eliminate the last digit
        }
        System.out.println(dec);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the binary number to convert to decimal : ");
        int binNum = sc.nextInt();

        binToDec(binNum);
    }
}
