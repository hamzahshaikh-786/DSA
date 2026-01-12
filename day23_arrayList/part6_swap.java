// package day23_arrayList;

import java.util.ArrayList;

public class part6_swap {
    public static void main(String[] args){
        // O(n)
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(2);
        list.add(9);
        list.add(3);
        list.add(6);

        // swap : idx --> 2, 4
        int temp = list.get(2);
        list.set(2, list.get(4));
        list.set(4, temp);

        System.out.println(list);

        // Tip : use var for idx1, idx2 !!
        
    }
}
