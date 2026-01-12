public class part14_typeCasting {
    public static void main(String[] args){
        // explicit conversion
        float a = 25.786f;
        int b = (int)a;
        System.out.println(b);

        // implicit conversion
        char ch = 'a';
        int num = ch;
        System.out.println(num);
    }
}
