import java.util.ArrayList;
import java.util.Scanner;

public class part17_assignment_q1 {

    // monone chk func :
    public static boolean monotoneChk(ArrayList<Integer> list){
        
        // processing : 
        boolean monotoneInc = true;
        boolean monotoneDec = true;
        for(int i=0; i<list.size()-1; i++){
            if (list.get(i) > list.get(i+1)) monotoneInc = false;
            if (list.get(i) < list.get(i+1)) monotoneDec = false;
        }
        return monotoneInc || monotoneDec;

    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        
        // taking inputs! (dont take input in fcntion ! --> bad dsignn )
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements : ");
        int n = sc.nextInt();

        System.out.println("Enter elements : ");
        // for(int i=0; i<list.size(); i++){
        for(int i=0; i<n; i++){
            list.add(sc.nextInt());   // not --> list.add(i) = sc.nextInt(); 
        }
        sc.close();


        System.out.println(monotoneChk(list));

    }
    
}