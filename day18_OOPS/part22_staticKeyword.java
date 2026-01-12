public class part22_staticKeyword {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.schoolName = "NHEA";  //warning solved -> "Student".schoolName = "NHEA" ,since it is same for all objects! and not asscociated to any 1 !! 
        System.out.println(s1.schoolName);   

        Student s2 = new Student();
        System.out.println(s2.schoolName);  //even s2 is set to NHEA (bcos static)
    }
}

class Student {
    String name;
    int rollNo;

    static String schoolName; 

    void setName(String name){
        this.name = name;
    }
    String getName(){
        return this.name;
    }
}
