import java.util.ArrayList;

public class part9_multiDimensionalAL {
    public static void main(String[] args){
        // ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();

        //     ArrayList<Integer> list1 = new ArrayList<>();
        //     list1.add(1);
        //     list1.add(2);

        //     ArrayList<Integer> list2 = new ArrayList<>();
        //     list2.add(3);
        //     list2.add(4);

        // mainList.add(list1);
        // mainList.add(list2);
        // System.out.println(mainList);

        // // Iteration on each : 
        // for(int i=0; i<mainList.size(); i++){
        //     ArrayList<Integer> currlist = mainList.get(i);
        //     for(int j=0; j<currlist.size(); j++){
        //         System.out.print(currlist.get(j)+" ");
        //     }
        //     System.out.println();
        // }


    // ----------------------------------------------------

    // creating outer main list
    ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();

        // creating inner lists
        ArrayList<Integer> list1 = new ArrayList<>(); 
        ArrayList<Integer> list2 = new ArrayList<>(); 
        ArrayList<Integer> list3 = new ArrayList<>(); 
        // populating inner lists!
        for(int i=1; i<=5; i++){
            list1.add(i*1);
            list2.add(i*2);
            list3.add(i*3);
        }

    // populating outer main list!
    mainList.add(list1);
    mainList.add(list2);
    mainList.add(list3);
    // also its not encessary that theer should be same number of elmenets in all inner lists!
    // list2.remove(2);
    // list2.remove(3);  //gltich !! since later index3 was chnged
    list2.remove(3);
    list2.remove(2); 

    // simple print !!
    System.out.println(mainList);

    // Traversing : 
    for(int i=0; i<mainList.size(); i++){
        ArrayList<Integer> currList = mainList.get(i);

        for(int j=0; j<currList.size(); j++){
            System.out.print(currList.get(j)+" ");
        }
        System.out.println();
    }

    
    }
}
