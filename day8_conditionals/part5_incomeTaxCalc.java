import java.util.Scanner;

public class part5_incomeTaxCalc{
    public static void main(String[] args){
        // INCOMETAX CLAC
        Scanner sc = new Scanner(System.in);

        // input
        System.out.println("Enter your Income : ");
        int income = sc.nextInt();
        float inc_tax;

        // processing
        if(income < 500000){
            inc_tax = 0*(income);
            // output
            System.out.println("Income tax = "+inc_tax);
        }
        else if(income >= 500000 && income <1000000){
            inc_tax = (0.2f)*(income);
            System.out.println("Income tax = "+inc_tax);
        }
        else{
            inc_tax = (0.3f)*(income);
            System.out.println("Income tax = "+inc_tax);
        }

    }
}