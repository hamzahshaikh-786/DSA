public class part7_butterflyPattern {

    // alt way(while revising  my appaoch)
        // butterfly pattern 
    public static void butterflyPattern (int n){
        // uper half
        int spaces = 2*n-2;
        for(int i=0; i<n; i++){
            // printing stars
            for(int j=0; j<=i; j++){
                System.out.print("*");
            }
            // printing spaces
            for(int j=0; j<spaces; j++){
                System.out.print(" ");
            }
            // printing stars
            for(int j=0; j<=i; j++){
                System.out.print("*");
            }
            spaces -= 2;
            System.out.println();
        }
        // lower half
        spaces = 0;
        for(int i=n-1; i>=0; i--){//see carefully for inverting if u strt with 0
            // printing stars
            for(int j=0; j<=i; j++){
                System.out.print("*");
            }
            // printing spaces
            for(int j=0; j<spaces; j++){
                System.out.print(" ");
            }
            // printing stars
            for(int j=0; j<=i; j++){
                System.out.print("*");
            }
            spaces += 2;
            System.out.println();
        }
        
        // // lower half
        // spaces = 0;
        // for(int i=0; i<n; i++){
        //     // printing stars
        //     for(int j=0; j<=n-i-1; j++){
        //         System.out.print("*");
        //     }
        //     // printing spaces
        //     for(int j=0; j<spaces; j++){
        //         System.out.print(" ");
        //     }
        //     // printing stars
        //     for(int j=0; j<=n-i-1; j++){
        //         System.out.print("*");
        //     }
        //     spaces += 2;
        //     System.out.println();
        // }

    }


    public static void main(String[] args){
        // apna clg approach
        int n = 5;
        // upper half
        for(int i=1; i<=n; i++){
            // printing stars
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            // printing spaces
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            // printing stars
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        
        // lower half
        for(int i=n; i>=1; i--){
            // printing stars
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            // printing spaces
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            // printing stars
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();

        }
    }
}