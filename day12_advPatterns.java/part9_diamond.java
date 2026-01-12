public class part9_diamond {
    public static void main(String[] args){
        int n =4;
        // upper half
        for (int i=1; i<=n; i++){
            // printing spaces
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // pinting stars
            for(int j=1; j<=(2*i)-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        // lower half
        for (int i=n; i>=1; i--){  //n-1 for single middle line !!
            // printing spaces
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // pinting stars
            for(int j=1; j<=(2*i)-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
