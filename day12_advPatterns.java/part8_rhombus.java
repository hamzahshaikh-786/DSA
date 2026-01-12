public class part8_rhombus {
    public static void main(String[] args){
        int n=5;
        // int m = 6; // --> not required
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=n; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
