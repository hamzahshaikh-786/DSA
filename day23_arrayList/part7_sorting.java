// import java.util.ArrayList;
// import java.util.Collections;  //OR
import java.util.*;

public class part7_sorting {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(6);

        System.out.println(list);
        Collections.sort(list);    //by def ascending
        System.out.println(list);

        // for descending !!
        Collections.sort(list, Collections.reverseOrder());  //now descendingg!
        System.out.println(list);
        // Comparators -- fnx logic to modify logic that may or may not be presnt in java by default! i.e. (here) how the sorting should be done,can apply on objs too!
        
    }
}
