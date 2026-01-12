import java.util.Arrays;

public class part5_findSubSets {

    // func for finding usbsets :
    public static void findSubSets(String str, String ans, int i){
        // base case :
        if (i == str.length()) {
            System.out.println(ans);
            return;
            // can add cndtional for printing "null" --> if spce is there!
        }

        // kaam : 
        // yes choice :
        findSubSets(str, ans+str.charAt(i), i+1);
        // no choice :
        findSubSets(str, ans, i+1);
    }

    public static void main(String[] args){
        String str = "abc";
        String ans = "";
        int i = 0;
        findSubSets(str, ans, i);
    }
}
