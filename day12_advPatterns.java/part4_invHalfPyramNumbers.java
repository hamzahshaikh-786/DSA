public class part4_invHalfPyramNumbers {
    public static void main(String[] args){
        int n = 5;
        // int m = 5;  --> not required
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i+1; j++){
                System.out.print(j+ " ");
            }
            System.out.println();
        }

        // NOTE : if u use i=n to 1--> then numbers will print as 54321 !! (here, wrong)

    }
}
