public class part5_floydsTriangle {

    // func to print floyds triangle
    public static void printFloydsTrangle(int n){
        int number = 1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(number+" ");
                number++;
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        int n = 5;
        printFloydsTrangle(n);
    }
}
