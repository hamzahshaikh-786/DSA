public class part20_abstract {
    public static void main(String[] args){
        Horse h1 = new Horse();
        h1.eat();
        h1.walk();

        Chicken ch1 = new Chicken();
        ch1.eat();
        ch1.walk();

        // prop 3 
        System.out.println(h1.color);

        h1.changeColor();
        System.out.println(h1.color);

        // prop 1 :  erroro if you create abstarct class object!!
        // Animal a1 = new Animal();   //--> yes crsschked!! --> gives error!
    }
}
// prop 1 : Whenever a class is abstract you cant make an obj of it!!
abstract class Animal{
    String color;

    // prop 3 : it can have constructor
    // (also evertyime when childs obj is made , thenn to its parent class contructor is called first, i.e. whochever is highest in hieracchy)
    Animal(){
        System.out.println("to check wheteher abstract class func is called first even when its child 's obj is made!(animal construcor called!)");
        color = "brown";
    }

    // prop 2 : Also it can contain both absrtract and non-abstract methods!!

    // non-abstract function : 
    void eat (){
        System.out.println("eats!");
    }

    // abstract function : (just gives idea of implmntation, not actual implmn)
    // every function must contain this abstract function , viceversa error!
    abstract void walk();
}

class Horse extends Animal{
    void walk(){
        System.out.println("walks on 4 legs");
    }

    // for proving prop 3 
    void changeColor(){
        color = "darkbrown";
    }

}

class Chicken extends Animal {
    void walk(){
        System.out.println("walks on 2 !!");
    }
}