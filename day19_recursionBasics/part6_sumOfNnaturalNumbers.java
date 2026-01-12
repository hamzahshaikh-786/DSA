public class part6_sumOfNnaturalNumbers {

    // func for sum of n natural numbers
    public static int sumOfN(int n){
        // your way : (but it doesnt use recsursion!!!) 
        // return (n*(n+1))/2;

        // your second way : (using recrsion!)
        if (n == 1) {
            return 1;
        }
        return n + sumOfN(n-1);

        // apna clg way : 
        // your second way only but just separated each step using variables!!
    }

    public static void main(String[] args){
        System.out.println(sumOfN(5));
    }
}
