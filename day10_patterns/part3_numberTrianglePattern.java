// package day10_patterns;   
//this line gives error : cound not load main ....

public class part3_numberTrianglePattern {
    public static void main(String[] args){
        // character traingle pattern : 
        int n = 5;
        char ch = 'A';
        for(int i=1; i<= n; i++){
            for (int j=1; j<=i ;j++)
            {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
    
}
