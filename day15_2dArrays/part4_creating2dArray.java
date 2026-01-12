import java.util.*;

public class part4_creating2dArray {

    // func for searching values
            public static void search(int matrix[][], int key){
                for(int i=0; i<matrix.length; i++){
                for(int j=0; j<matrix[0].length; j++){
                    if (matrix[i][j] == key) {
                        System.out.println("Found!");
                    } else{   // "else" logic wrong : use flags / or boolean (break will break the loop after printing)
                        System.out.println("Not Found !");
                    }
                }
            }
            }

// 'mouse roll'+ '-' to align viewing !! (reduce screen size)
//     | Function                   | Issue                                   | Correct Fix                                       |
// | -------------------------- | --------------------------------------- | ------------------------------------------------- |
// | `search()`                 | `else` printed for every mismatch       | Use a `boolean found` flag or `return` once found |
// | `findLargestAndSmallest()` | potential logic loss if using `else if` | use two separate `if` statements                  |


    // func for fidnding largest and smallst values!
    public static void findLargestAndSmallest(int matrix[][]){
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;

        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                largest = Math.max(largest, matrix[i][j]);
                smallest = Math.min(smallest, matrix[i][j]);
            }
        }

        System.out.println("Largest : "+largest);
        System.out.println("Smallest : "+smallest);
    }

    public static void main(String[] args){
        // creating a 2d matrix
        int matrix[][] = new int[3][3]; 

        // inpputting values
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 2d Array elements : ");
        int n = matrix.length;
        int m = matrix[0].length;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        // outptting values
        System.out.println("Matrix O/p is : ");
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }

        // searching values
        System.out.println("Search results : ");
        search(matrix, 5);
        
        // finding smallest / largest values form the matrix
        System.out.println("Largest/Smallest func results : ");
        findLargestAndSmallest(matrix);
        
    }
}
