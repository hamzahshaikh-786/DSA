// package day23_arrayList;

// step 1 : 
// import java.util.*;    //immports all including arraylist
import java.util.ArrayList;  // just imports arrayList!!

public class part1_defArrayList {
    public static void main(String[] args){

        // step 2: 
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Boolean> list2 = new ArrayList<>();
        // llly for 'float' etc etc ..

        // 'vectors' in cpp ; in java 'arrayList' !!

        // in java ArrayList is part of : Java Collection Framework!
        // to use inbuilt adat structures no need of making from scratch !
        // like arrayList , we werent needed to make it form scratch!

        //  lec 2 : opertaions on ArrayList ---------------------

        //  op 1 : add -> o(1)
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        
        // list.add(5, 6);   //O(n)  !!!--> impp !
        System.out.println(list);

        // // op 2 : get --> o(1)
        // int elmnt = list.get(1);
        // System.out.println(elmnt);

        // // op3 : remove -> O(n)
        // list.remove(1);

        // // op 4 : set (replace) --> O(n)
        // list.set(1, 12);

        // // op 5 : contains --> O(n)
        // System.out.println(list.contains(2));
        // System.out.println(list.contains(23));

        //  lec 03 : .size()  ; iteration ------------------------------

        // // size --> METHOD !!
        // System.out.println(list.size());   //5

        // // can iterate too !!
        // for(int i =0; i<list.size(); i++){
        //     System.out.print(list.get(i)+" ");
        // }
        

    }
}
