public class part13_hierarchialInheritance {
    public static void main(String[] args){
        Bird chidiya = new Bird();

        chidiya.eat();  //similar to Bird, Fish can also use Animal properties!

        // chidiya.swim();  //errror --> cannot access its sibling Class
        // since it wanst extended/Inherited from there!!
        // both can only use Parent class props!!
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

class Bird extends Animal{
    void fly(){
        System.out.println("Flies!");
    }
}
