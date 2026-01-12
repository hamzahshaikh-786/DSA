import java.util.*;

public class part3_part8_calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        
        int continuee = 1;
        while (continuee == 1) {
            // input
            // System.out.println("enter num 1");
            int num1 = sc.nextInt();
            sc.nextLine();

            // System.out.println("Enter opern to be performed : ");
            char opern = sc.next().charAt(0);
            sc.nextLine();

            // System.out.println("Enter num 2 : ");
            int num2 = sc.nextInt(); 
            sc.nextLine();

            switch (opern) {
                case '+':
                    System.out.println(num1 + "+" + num2 + "=" + (num1 + num2));
                    break;
                    
                case '-':
                    System.out.println(num1 + "-" + num2 + "=" + (num1 - num2));
                    break;
            
                default:
                System.out.println("Invalid Input!");
                    break;
            }

            // while loop condition updation
            System.out.println("enter 0 to stop or 1 to continue");
            continuee = sc.nextInt();

        }



    }
}
