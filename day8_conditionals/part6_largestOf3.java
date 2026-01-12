public class part6_largestOf3 {
    public static void main(String[] args){
        int a=172, b=97, c=786;
        if (a>=b && a>=c) {
            System.out.println("a is greatest");
        }
        else if (b>=c) {
            System.out.println("b is greatest");
        }
        else{
            System.out.println("c is greatest");
        }
    }
}
