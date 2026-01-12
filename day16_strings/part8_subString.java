public class part8_subString {

    // func to get substring (User Defined)
    public static String getSubString(String str, int StartIndex, int endIndex){
        String subString = "";
        for(int i=StartIndex; i<=endIndex-1; i++){
            subString += str.charAt(i);
        }
        return subString;
    }

    public static void main(String[] args){
        String str = "Hello World";

        // user Defined Funnction
        System.out.println(getSubString(str, 0, 7));

        // inBuilt Function
        System.out.println("Inbuilt func : " +str.substring(0, 7));
    }
}
