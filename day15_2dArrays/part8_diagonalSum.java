public class part8_diagonalSum {
    public static void main (String[] args){
        int matrix[][] = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        int n = matrix.length;
        int m = matrix[0].length;    // m wasnt reqired !!

        int sum=0;
        int sum1 = 0;

        for(int i=0; i<n; i++){     //not even scond loop was reqd !!
                // primry diag sum
                    sum += matrix[i][i];
                // secondary diagonal sum 
                if(i != n-1-i)
                    sum1 += matrix[i][n-1-i];
                }
        System.out.println("Primary Diagonal : "+sum);
        System.out.println("Secondary Diagonal : "+sum1);

        System.out.println(sum + sum1);
    }
}
