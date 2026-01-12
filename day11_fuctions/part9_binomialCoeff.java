public class part9_binomialCoeff {

    public static int factorial(int n){
        int fact = 1;
        for(int i=1; i<=n; i++){
            fact *= i;
        }
        return fact;
    }

    public static int binomialCoeff(int n, int r){
        // r cant be greater than n
        if (r > n) {
            System.out.println("r cant be greater than n");
            return 0;
        }
        int n_fact = factorial(n);
        int r_fact = factorial(r);
        int nmr_fact = factorial(n-r);
        return n_fact/(r_fact*nmr_fact);
    }


    public static void main (String[] args){
        System.out.println("Bino Coeff : "+binomialCoeff(6,7));
    }
}
