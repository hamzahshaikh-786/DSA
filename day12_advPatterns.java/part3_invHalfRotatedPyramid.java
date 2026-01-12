public class part3_invHalfRotatedPyramid {
    public static void main(String[] args){
        int n =5;
        int m = 4;

        // // simple pyrmaid
        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        
        // inv rotated half pyramid
        for(int i=1; i<=n; i++){
            // extra part for spaces
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // printing stars
            for(int j=1; j<=i; j++){
                System.out.print("*");  //for pyramid add a a spce!
            }
            System.out.println();
        }        
    }
}