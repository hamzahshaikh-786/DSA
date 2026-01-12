public class part10_inheritance {
    public static void main(String[] args){
        Fish f1 = new Fish(); 
        f1.swim();
        f1.eat();     //successfully inherited after adding "extends Animal"
        f1.breathe(); //successfully inherited after adding "extends Animal"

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

class Fish extends Animal{
    int fins;

    void swim(){
        System.out.println("Swims!");
    }
}
