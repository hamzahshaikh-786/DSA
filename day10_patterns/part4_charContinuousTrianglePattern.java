public class part4_charContinuousTrianglePattern {
     public static void main(String[] args){
        // character traingle pattern : 
        int n = 5;
        char ch = 'A';   //for continuous pattern we kept it out of loops and not after one loop!!
        for(int i=1; i<= n; i++){
            int num = 1;
            for (int j=1; j<=i ;j++)
            {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}
