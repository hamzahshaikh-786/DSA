import java.util.Scanner;

public class part13_typeConv{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number : ");
        float f1 = sc.nextInt();
        // float f1 = sc.nextLong();   // possible
        // long f1 = sc.nextFloat();   // cant doo!
        System.out.println(f1);
    }
}