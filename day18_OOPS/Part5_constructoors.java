public class Part5_constructoors {
    public static void main(String[] args){
        //creating obj called s1
        Student s1 = new Student("Hamzah", 786);
        // acessing using refernce variable
        System.out.println(s1.name);
        System.out.println(s1.rollNo);
    } 
}

// making classs student
class Student{
    // props
    String name;  // if kept uninitialized , contains "null"
    int rollNo;   // if kept uninitialized , it contains "0" !!

    // can make geeters setters(functions) too!

    // Constructor
    Student(String name, int rollNo){
        this.name = name;
        this.rollNo = rollNo;  

        // can also write any sout without any parameter 
        System.out.println("contrsutor is bvbeing called...");
    }

}
