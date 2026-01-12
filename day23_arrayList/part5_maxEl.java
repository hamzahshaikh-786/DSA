// package day23_arrayList;

import java.util.ArrayList;

public class part5_maxEl {
    public static void main(String[] args){
        // O(n)
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(3);
        list.add(9);
        list.add(5);
        list.add(4);

        int max = Integer.MIN_VALUE;
        for(int i=0; i<list.size(); i++){
            if (list.get(i) > max) {
            max =  list.get(i);
            }
            // max = Math.max(max, list.get(i));
        }

        System.out.println("The largest element is : "+ max);
    }
}
