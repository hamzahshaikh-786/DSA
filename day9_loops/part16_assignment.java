import java.util.*;
public class part16_assignment{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        // // q1
        // for(int i=0; i<5; i++){
        //     System.out.println("Hello World");
        //     i+=2;
        // }

        // // q2
        int opinion;
        int num;

        int evenSum =0;
        int oddSum =0;
        do{
            System.out.println("Enter a number");
            num = sc.nextInt();

            if (num % 2 == 0) {
                evenSum += num;
            } else {
                oddSum += num;
            }
            System.out.println("eneter 1 to continue or 0 to STOP : ");
            opinion = sc.nextInt();
        }while(opinion != 0);

        System.out.println("Even sum : "+evenSum);
        System.out.println("Odd sum : "+oddSum);
    }
}