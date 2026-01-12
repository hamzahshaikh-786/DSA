public class part17_methodOverRiding {
    public static void main(String[] args){
        Deer d1 = new Deer();
        d1.eat();
    }
}

// Method OverRiding
class Animal {
    void eat(){
        System.out.println("eats anything");
    }
}

class Deer extends Animal{
    void eat(){
        System.out.println("eats grass!");
    }
}