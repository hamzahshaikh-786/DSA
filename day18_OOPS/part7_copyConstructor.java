public class part7_copyConstructor {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Hamzah";
        s1.rollNo = 786;
        s1.password = "abcd";
        System.out.println(s1.name + s1.rollNo + s1.password);
        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 80;

        // suppose wo ldka bhool gya --> we now have tomake a new obj for him!

        // we'll use a copy constructor !!
        Student s2 = new Student(s1);

        // System.out.println(s2.name); // null
        // // since we passed s1 but ddint copied its values indivdually (name, rollno)
        // separtaely!!

        // now we copied !! (eg. this.name = s1.name)
        System.out.println(s2.name); // o/p : Hamzah

        s2.password = "xyz";
        System.out.println(s2.password);

        // lets try keeping another name though we kept of s1 as this.name =s1.name
        s2.name = "Moja";
        System.out.println(s2.name); // updated !! o/p : Moja

        s1.marks[2] = 100;
        // chnged even in s2, though copy was done before this line bcos of shallow cpy
        for (int i = 0; i < 3; i++) {
            System.out.println(s2.marks[i]);
        }
        // for crsscchking of deep copy
        // for(int i=0; i<3; i++){
        // System.out.println(s1.marks[i]);
        // }

    }

}

// making a class
class Student {
    // props
    String name;
    int rollNo;
    String password;
    int marks[];

    // funcx

    // constructors
    Student() {
        marks = new int[3];
    }

    // // shallow copy (update in part8)
    // Student(Student s1) {
    //     marks = new int[3];
    //     this.name = s1.name;
    //     this.rollNo = s1.rollNo;
    //     // this.marks = s1.marks;
    // }

    // deep copy
    Student (Student s1){
    marks = new int[3];
    this.name = s1.name;
    this.rollNo = s1.rollNo;

    // this.marks = s1.marks; X X --> used for shallow copy

    // for deep copy : 
    this.marks[0] = s1.marks[0];
    this.marks[1] = s1.marks[1];
    this.marks[2] = s1.marks[2];

    // OR

    for(int i=0; i<marks.length; i++){ //s2 remains unchnaged!!
    this.marks[i] = s1.marks[i];
    }

    System.out.println("s1.marks == this.marks ? " + (s1.marks == this.marks));
    // for crsschk of deep copy!
    }
}