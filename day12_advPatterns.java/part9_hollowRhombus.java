public class part9_hollowRhombus {
    public static void main(String[] args){
        
        int n=5;
        // int m = 6; // --> not required
        for(int i=1; i<=n; i++){
            // printing spaces
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // printing stars
            for(int j=1; j<=n; j++){
            if (i==n || j==n || i==1 || j==1) {
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
            }
            // next line!
            System.out.println();
        }
    }
}
