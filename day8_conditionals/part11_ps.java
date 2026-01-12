import java.util.Scanner;

public class part11_ps {

    // Leap Year or Not!!
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter Year : ");
        int year = sc.nextInt();

        boolean x = (year%4==0);
        boolean y = (year %100 !=0);
        boolean z = (year%100==0) && (year%400==0);

        if (x && (y||z)) {
            System.out.println("The year is Leap!!");
        }else{
            System.out.println("The year is not leap!!");
        }
    }
}
