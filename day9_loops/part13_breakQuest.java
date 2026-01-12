import java.util.*;
public class part13_breakQuest {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);

        while (true) {
            System.out.println("Enter a number but not a mul of 10:");
            int input = sc.nextInt();

            if (input%10 == 0) {
                break;
            }

            System.out.println(input);
        }
        sc.close();  // a good practice !!
    }
}
