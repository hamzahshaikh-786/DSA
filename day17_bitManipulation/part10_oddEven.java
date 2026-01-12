public class part10_oddEven {

    // func to get even or odd!? using "Bit Manipulaltion"
    public static void isoddEven(int n){
        if( (n&1) == 0){
            System.out.println("Even!");
        } else {
            System.out.println("Odd!");
        }
    }

    public static void main(String[] args){
        isoddEven(786);
    }
}
