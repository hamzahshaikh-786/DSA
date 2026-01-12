public class part16_methodOverLoading {
    public static void main(String[] args){
        Calsi c1 = new Calsi();
        System.out.println(c1.sum(2, 3));
        System.out.println(c1.sum((float)2, 3.0F));
        System.out.println(c1.sum(2, 3, 3));
    }
}

class Calsi {
    // Method Overloading
    int sum (int a, int b){
        return a+b;
    } 
    float sum (float a, float b){
        return a+b;
    } 
    int sum (int a, int b, int c){
        return a+b+c;
    } 
}