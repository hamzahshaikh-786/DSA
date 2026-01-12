public class part23_superKeyword {
    public static void main(String[] args){
        Horse h1 = new Horse();
        System.out.println(h1.color);  //overrided color value by horse constructor though animal constructor was called and initialized at first!! 

        // checking wheteher chmged parents prperty
        System.out.println(h1.color);
    }
}

class Animal {
    String name;
    String color; 

    Animal() {
        color = "brown"; //just for another crsschk 
        System.out.println("Animal constructor is called!");
    }
}

class Horse extends Animal {
    Horse() {
        super(); //without it also, java insrerts this automatically as the first line in the constructor !!
        color = "Dark Brown"; //just for another crsschk 
        System.out.println("Horse constructor is called!");

        // accessing PARENT class property 
        super.color = "Blue";
        // again chnged both parent's property AND overriden(Dark Brown) too!!
        // (since it was wriiten after horse constructors color setting statement)
    }
}
