// inputs in java

import java.util.Scanner;

public class part9_inputs {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Enter a number , name and bool : ");
        int nmber = sc.nextInt();
        sc.nextLine();

        String name = sc.nextLine();

        boolean bool = sc.nextBoolean();
        
        System.out.println(nmber);
        System.out.println(name);
        System.out.println(bool);
    }
}
