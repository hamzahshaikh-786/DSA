public class part11_bonusLive {

    // q1 : func for num pyramid
    public static void numPyramid(int n){
        for(int i=1; i<=n; i++){
            // printing spaces
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }

    // q2 : palndromic pyramid
    public static void palindromicPyramid(int n){
        for(int i=1; i<=n; i++){
            // printing spaces
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // printing descending numbers
            for(int j=i; j>=1; j--){
                System.out.print(j);
            }
            // printing ascedning numbers
            for(int j=2; j<=i; j++){
                System.out.print(j);
            }
            // moving to next Line
            System.out.println();
        }
    }

    // aly way (Striver's approach) : 
    // func for printing palndromic pyramid
    public static void palindromicPyramid2(int n){
        for(int i=1; i<=n; i++){
            // printing spaces
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // prnting stars
            for(int j=1; j<=(2*i)-1; j++){
                if (j <= i) { //after half
                    System.out.print(i-j+1);
                } else {
                    System.out.print(j-i+1);
                }
            }
            // moving to next Line
            System.out.println();
        }
    }
    
    public static void main(String[] args){
        // number pyramid
        // numPyramid(5);

        // palindromic pyramidof numbers 
        palindromicPyramid(4);
        palindromicPyramid2(5);
        
    }
}
