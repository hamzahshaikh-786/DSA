import java.util.*;

public class part11_assignmentQuest1 {
    public static void main(String[] args) {
        int matrix[][] = new int[3][3];

        int n = matrix.length;
        int m = matrix[0].length;

        // taking input matrix : 
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter matrix elements : ");
        for(int i=0; i<=n-1; i++){
            for(int j=0; j<=m-1; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        // processing (Main Logic) : 
        int cntr = 0;
        for (int i = 0; i <= n - 1; i++) {
            for (int j = 0; j <= m - 1; j++) {
                if (matrix[i][j] == 7) {
                    cntr++;
                }
            }
        }

        // Outputting : 
        System.out.println("no of times 7 present : " + cntr);
    }
}
