public class part17_assignment {
    public static void main(String[] args){
        // q1 q2 q3
        
        // q4 : result type = double(largest datatype)
        int a = 98;
        byte  b = 97;
        short c = 786;
        long d = 987;
        char e = 'a';
        System.out.println(a+b+c+d+e);    //all promoted to long i.e. 2065L
        System.out.println(String.valueOf(a+b+c+d)+e);

        // q5 : 
        int $ = 786;
        System.out.println($);  //786 (correct var name!)
    }
}
