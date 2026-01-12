public class part11_assignmentQuest2 {
    public static void main(String[] args){
        // input (similar to pre quest)
        int matrix[][] = {{1,4,9},{11,4,3},{2,2,3}};

        int m = matrix[0].length;

        // Process (Main Logic) : 
        int sum = 0;
        for (int i = 1; i <= 1; i++) {
            for(int j=0; j<=m-1; j++){
                sum += matrix[i][j];
            }
        }

        // output :
        System.out.println("Sum of second row is : "+sum);
    }
}
