import java.util.ArrayList;

public class part13_pairsum1 {
    
    // // fucn for Pair sum 1 : 

    //  (Brute frc Approach --> O(n^2))
    // // Brute Frc --> finding all possible pairs !!
    // public static boolean pairSum1(ArrayList<Integer> list, int target){
    //     for(int i=0; i<list.size()-1; i++){
    //         for(int j=i+1; j<list.size(); j++){
    //             if(list.get(i) + list.get(j) == 5){
    //                 return true;
    //             }
    //         }
    //     }
    //     return false;
    // }
 
    // optimized approach applicable bcos its written 'sorted' --------------
    // TC --> O(n)
    public static boolean pairSum1(ArrayList<Integer> list, int target) {
        int lp = 0;
        int rp = list.size()-1;

        while (lp < rp) {
            // case 1 : 
            if (list.get(lp) + list.get(rp) == target) {
                return true;
            }

            // case 2 :
            if (list.get(lp) + list.get(rp) < target) {
                lp++;
            } else {
                // case 3 : 
                rp--;
            }
        }
        return false;
    }


    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);

        int target = 5;  //int target = 50 --> false

        System.out.println(pairSum1(list, target));
    }
}
