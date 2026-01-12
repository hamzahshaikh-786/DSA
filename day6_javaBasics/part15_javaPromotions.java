public class part15_javaPromotions {
    public static void main(String[] args ){
        char ch = 'a';
        char ch2 = 'b';
        System.out.println(ch2 - ch);  //98-97 = 1

        int a = 98;
        byte  b = 97;
        short c = 786;
        long d = 987;
        char e = 'a';
        System.out.println(a+b+c+d+e);  //all promoted to long i.e. 2065L

        byte b1 = 5;
        // b1 = b1*2;  //--> Mistake!!
        b1 = (byte) (b1*2);    //(byte), brackets is also impp!
        System.out.println(b);


    }
}
