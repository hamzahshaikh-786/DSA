import java.util.*;

public class part24_solvedProblems {
    public static void main(String[] args){
        
        
    }
}

class Complex {
    int real;
    int imag;

    Complex(int r, int i){
        real = r;
        imag = i;
    }

    // method to add two numbers
    Complex complex_add (Complex c, Complex d){
        return new Complex(c.real+d.real, c.imag+d.imag);
    }
}