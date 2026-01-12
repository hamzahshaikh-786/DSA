import java.util.*;

public class part2_inputOutput {

    // func to print all letters of the word (Part 5)
    public static void printLetters(String str){
        for (int i = 0; i < str.length(); i++) {
            System.out.print(str.charAt(i)+" ");
        }
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // Taking input
        System.out.println("## Taking Inputs !!");
        System.out.println("Enter a String with one word : ");
        String str = sc.next();
        sc.nextLine();   //CONSMES LEFT OVER WORDS!
        
        System.out.println("Enter a new String with multiple words : ");
        String str2 = sc.nextLine();
        
        
        // Giving Output
        System.out.println("## Giving Outputs !!");
        System.out.println(str);
        System.out.println(str2);
        
        
        // -----------------------------------------------
        // PART 3
        System.out.println("## Giving Length !!");
        System.out.println(str.length());
        
        
        
        
        // -----------------------------------------------
        // PART 4 (CONCATENATION)
        System.out.println("## Concatenation !!");
        System.out.println(str + str2);
        
        
        
        // ------------------------------------------------
        // Part 5 (charAt Method)
        System.out.println("## charAt Method !!");
        System.out.println(str.charAt(0));

        // printing all character usng the charAt mEthod using user defined func
        System.out.println("charAt method using Function : ");
        String str3 = "Hamzah Shaikh";
        printLetters(str3);




    }
}
