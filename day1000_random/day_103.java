public class day_103{

    // func for straicase serch :
    public static boolean stairCase(int matrix[][], int key) {
        
        int n = matrix.length;
        int m = matrix[0].length;

        int i=0;
        int j=m-1;

        while (i<=n-1 && j>=0) {
            if (key == matrix[i][j]) {
                System.out.println("found at: "+i+","+j);
                return true;
            } else if (key < matrix[i][j]) {
                j--;
            } else {
                i++;
            }
        }
        
        System.out.println("Not Found!");
        return false;
    }

    public static void spiralMat(int mat[][]){
        int n = mat.length;
        int m = mat[0].length;
        
        int startRow = 0;
        int endRow = n-1;
        int startCol = 0;
        int endCol = m-1;
        
        while (startRow<= endRow && startCol <= endCol) {
            for(int i=startCol; i<=endCol; i++){
                System.out.print(mat[startRow][i]+" ");
            }
            startRow++;
            for(int i=startRow; i<=endRow; i++){
                System.out.print(mat[i][endCol]+" ");
            }
            endCol--;
            for(int i=endCol; i>=startCol; i--){
                System.out.print(mat[endRow][i]+" ");
            }
            endRow--;
            for(int i=endRow; i>=startRow; i--){
                System.out.print(mat[i][startCol]+" ");
            }
            startCol++;
            
        }
    }
    
    public static void diagonalSum(int mat[][]){
        int n = mat.length;
        int m = mat[0].length;

        int sum=0;
        int sum1=0;

        for(int i=0; i<n; i++){
            sum += mat[i][i];
            sum1 += mat[i][n-1-i];
        }

        System.out.println(sum+" "+sum1);
    }

    public static void main(String[] args){
        int matrix[][] = {
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {27, 29, 37, 48},
            {32, 33, 39, 50}
        };
        int key = 33;
        System.out.println(stairCase(matrix, key));

        spiralMat(matrix);
        System.out.println();

        diagonalSum(matrix);

    }
}