import java.util.*;
public class part2_3_creatingArrays {
    public static void main(String[] args){
        // creating arrays
        int marks[] = new int[50];

        // alternate 2nd way
        int marks1[] = {99, 98, 82};
        // this also works fine! below one
        int[] marks2 = {99, 98, 82};

        // inputiing arrays
        Scanner sc = new Scanner(System.in);

        System.out.println("enter phy chem and math marks : ");
        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();

        // outpt
        System.out.println("phy : "+marks[0]);
        System.out.println("chem : "+marks[1]);
        System.out.println("math : "+marks[2]);

        // updates
        marks[2] = marks[2] + 1;   // or directtly "= 100"
        System.out.println("updated math marks are : "+marks[2]);

        // length
        System.out.println(marks.length);  //50

    }
}

