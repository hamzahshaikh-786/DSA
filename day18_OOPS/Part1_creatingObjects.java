public class Part1_creatingObjects {
        public static void main(String[] args){
            Pen p1 = new Pen();  //create pen obj  called p1

            System.out.println(p1.color);   // null

            p1.setColor("Blue");   // set to blue (using function)
            System.out.println(p1.color);   // blue   (displayed using property)

            // alternately   (for p1.setTip(7);)
            p1.tip = 7;
            System.out.println(p1.tip);
        }
}

class Pen {
    // props + funcx

    // props :  
    String color;
    int tip;

    // funx : 
    void setColor(String newColor){
        color = newColor;
    }
    void setTip(int newTip){
        tip = newTip;
    }

}