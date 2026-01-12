// package day23_arrayList;

import java.util.ArrayList;

public class part4_revAnarrayList {
    public static void main(String[] args){
        
        // lec 04 : print rev of an AL (ArrayList) -----------------
        // TC : O(n)
        ArrayList<Integer> revThislist = new ArrayList<>();
        revThislist.add(1);
        revThislist.add(2);
        revThislist.add(3);
        revThislist.add(4);
        revThislist.add(5);

        System.out.println("Original List : "+ revThislist);

        for(int i=revThislist.size()-1; i>=0; i--){
            System.out.print(revThislist.get(i)+ " ");
        }


    }
}
