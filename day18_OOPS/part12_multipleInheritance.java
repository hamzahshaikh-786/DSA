public class part12_multipleInheritance {
    public static void main(String[] args){
        Cat fifi = new Cat();   //Object is of "class Cat" !!
        fifi.eat();    //accessed abv to abv class (Animal) 
        fifi.legs = 4;   //accessed just abv class (Mammals)
        System.out.println(fifi.legs);
    }
}

class Animal{
    String color;

    void eat(){
        System.out.println("Eats!");
    }

    void breathe(){
        System.out.println("Breathes!");
    }
}

class Mammals extends Animal {
    int legs;
}

class Cat extends Mammals {
    String breed;
}
