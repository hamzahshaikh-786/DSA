public class part7_spiralMat{
    public static void main(String[] args){
        int matrix[][] = {{1, 2, 3, 4},
                        {5, 6, 7, 8},
                        {9, 10, 11, 12},
                        {13, 14, 15, 16}
                    };

        int n = matrix.length;
        int m = matrix[0].length;
        
        int startRow = 0;
        int endRow = n-1;
        int startCol = 0;
        int endCol = m-1;

        while(startRow<= endRow && startCol <= endCol){
            // printing first row
            for(int i=startCol; i<=endCol; i++){
                System.out.print(matrix[startRow][i] + " ");
            }
            startRow++;
            // printing last col
            for(int i=startRow; i<=endRow; i++){
                System.out.print(matrix[i][endCol] + " ");
            }
            endCol--;
            // printing last row
            for(int i=endCol; i>=startCol; i--){
                // if (startCol == endCol) {   // not reqd. since u r eliminating that row/col after eacg for loop 
                //     break;
                // }
                System.out.print(matrix[endRow][i] + " ");
            }
            endRow--;
            // prnting first col
            for(int i=endRow; i>=startRow; i--){
                // if (startRow == endRow) {
                //     break;
                // }
                System.out.print(matrix[i][startCol] + " ");
            }
            startCol++;
            
            // System.out.println(); // not required!!
        }
    }
}