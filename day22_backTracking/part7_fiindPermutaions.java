public class part7_fiindPermutaions {

    // func to findPermuaution :
    public static void findPermutation(String str, String ans) {
        // base case :
        if (str.length() == 0) {
            System.out.println(ans);
            return;
        }

        // kaam :
        for(int i=0; i<str.length(); i++){
            // adding a choice to answer 
            char curr = str.charAt(i);

            // removing added choice form rest
            // "abcde" --> remove 'c' --> "ab"+"de" = "abde"
            String newStr = str.substring(0, i) + str.substring(i+1);

            // recsive call 
            findPermutation(newStr, ans+curr);
            // avoid mutating directly to str, ans, etc things
        }   
    } 

    public static void main(String[] args){
        String str = "abc";
        String ans = "";
        findPermutation(str, ans);

    }
}
