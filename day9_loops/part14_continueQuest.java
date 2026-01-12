import java.util.*;

public class part14_continueQuest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int input;
        do{
            System.out.println("Eneter a number : ");
            input = sc.nextInt();

            if (input%10 == 0) {
                continue;
            }
            System.out.println(input);
        }while(true);
        
    }
}
