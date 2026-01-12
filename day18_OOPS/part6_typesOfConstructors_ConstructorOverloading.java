public class part6_typesOfConstructors_ConstructorOverloading {
    public static void main(String[] args){
        Student s1 = new Student();

        Student s2 = new Student("Hamzah");
        System.out.println(s2.name);

        Student s3 = new Student(786);
        System.out.println(s3.rollNo);

        
    }
    
}

// making a class
class Student{
    // props
    String name;
    int rollNo;

    // funcx

    // constructors
    // CONSTRUCTOR OVERLOADING !!!
    Student(){
        System.out.println("Non-Parameterized contsructor");
    }

    Student(String name){
        System.out.println("Parameterized contrustor");
        this.name= name;
    }

    Student(int rollNo){
        this.rollNo = rollNo;
    }


}