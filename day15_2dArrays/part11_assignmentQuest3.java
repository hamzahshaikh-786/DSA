public class part11_assignmentQuest3 {
    public static void main(String[] args){
        // input : 
        int matrix[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};

        // process (Main Logic) : 
        int n= matrix.length;
        int m = matrix[0].length;

        // output : 
        // //works only for square matrix, for rect --> out of bound error!
        // System.out.println("Transpose Matrix : ");
        // for(int i=0; i<=n-1; i++){
        //     for(int j=0; j<=m-1; j++){
        //         System.out.print(matrix[j][i]+" ");
        //     }
        //     System.out.println();
        // }

        // works for both square and rectagluar matrix !!
        // see conditions !
        System.out.println("Transpose Matrix : ");
        for (int i = 0; i < m; i++) {        // loop over columns
            for (int j = 0; j < n; j++) {    // loop over rows
                System.out.print(matrix[j][i] + " ");
            }
            System.out.println();
        }
    }
}
