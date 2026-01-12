public class part21_interfaces {
    public static void main(String[] args){
        // object --> for total abstraction
        Queen q = new Queen();
        q.moves();

        // object --> for multiple inheritance
        Bear b1 = new Bear();
        b1.herbivores();
        b1.carnivores();

    }
}

// TOTAL ABSTRACTION : 
// interface
interface chesPlayer{
    void moves();
}

// class
class Queen implements chesPlayer{
    public void moves(){  //without public error!!
        System.out.println("up, down, rt, lft, diagonally (in all 4 dirns)");
    }
}

// class
class King implements chesPlayer{
    public void moves(){
        System.out.println("Up Down, rt lft, diagonal - (by 1 step)");
    }
}

// MULTIPLE INHERITANCE
interface herbivore {
    void herbivores();
}
interface carnivore{
    void carnivores();
}
class Bear implements carnivore, herbivore{ //using ","->for multiple inhehritance
    public void herbivores(){
        System.out.println("this is herbivorous animal");
    }
    public void carnivores(){
        System.out.println("& carnivorous too!");
    }
}