import java.util.ArrayList;
import java.util.Collections;

public class part17_assignment_q2 {

    // func for loely pairs in an arrayList 
    public static ArrayList<Integer> lonely(ArrayList<Integer> list){
        ArrayList<Integer> result = new ArrayList<>();

        // stp 1 : 
        Collections.sort(list);

        // Step 2: check for lonely numbers
        for (int i = 0; i < list.size(); i++) {
            int curr = list.get(i);

            boolean leftOk = (i == 0) || (list.get(i - 1) + 1 < curr);
            boolean rightOk = (i == list.size() - 1) || (list.get(i + 1) - 1 > curr);

            if (leftOk && rightOk) {
                result.add(curr);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(5);
        list.add(6);
        list.add(8);

        // func call for lonely paisr prblm 
        System.out.println(lonely(list));
    }
}
