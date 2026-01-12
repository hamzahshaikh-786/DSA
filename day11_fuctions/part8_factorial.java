import java.util.Scanner;

public class part8_factorial{

    // func to find factorial
    public static int calcFact(int n){
        int prod = 1;
        for(int i=1; i<=n; i++){
            prod *= i;
        }
        return prod;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number to find factorial : ");
        int n = sc.nextInt();

        int result = calcFact(n);
        System.out.println("The factorial is : "+result);
    }
}