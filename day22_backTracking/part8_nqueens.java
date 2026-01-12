public class part8_nqueens {

    // fnc for nQueens :
    public static void nQueens(char board[][], int rowNum){
        // bas case :
        if (rowNum == board.length) {
            printBoard(board);
            // break; //cannot use outside if / switch!
            // return true; //for 1 soln (extension) only; also use boolean
            return;
        }
        
        // kaam :
        for(int j=0; j<board.length; j++){
            if(isSafe(board, rowNum, j)){
                board[rowNum][j] = 'Q';
                nQueens(board, rowNum+1);
                // if( nQueens(board, rowNum+1)){
                //    return true;
                // }   //for 1 soln (extension) only
                board[rowNum][j] = 'X';
            }
        }
        // return false; //for 1 soln (extension) only 
    }

    // func for chceking saftey :
    public static boolean isSafe(char board[][], int row, int col){
        // checking vertical safety :
        // for (row=row-1; row>=0; row--) {  //dont mutate parametrs!!
        for (int i=row-1; i>=0; i--) {
            if(board[i][col] == 'Q'){
                return false;
            }
        }

        // checking diagonal left safety :
        for(int i=row-1, j=col-1; i>=0 && j>=0; i--, j--){
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        
        // checking diagonal right safety :
        for(int i=row-1, j=col+1; i>=0 && j<board.length; i--, j++){
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;  // if anyone abv executed --> the execution will never reach here !!
    }

    // ffunc for printing board : 
    public static void printBoard(char board[][]){
        System.out.println("------------------chess board------------------");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] +" ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        int n = 5;
        char board[][] = new char[n][n];

        // mistake : forgot to initialize !
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                // System.out.println('X');  //wrong --> stroe them !!
                board[i][j] = 'X';
            }
        }

        nQueens(board, 0);   //0 is rownum

        //for 1 soln (extension) only :
        // if (nQueens(board, 0)) {
        //     System.out.println("possible");
        //     printBoard(board);
        // } else {
        //     System.out.println("Not Possible!");
        // }

    }
}

// extra :
//  i<board.length           // rows
//  j<board[0].length    // columns

