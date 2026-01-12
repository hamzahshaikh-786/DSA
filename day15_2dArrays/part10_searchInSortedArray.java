public class part10_searchInSortedArray {
    public static void main(String[] args){
        int matrix[][] = {
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {27, 29, 37, 48},
            {32, 33, 39, 50}
        };

        int n= matrix.length;
        int m = matrix[0].length;

        int key = 33;

        int i=0;
        int j=m-1;
        // Logic — “Staircase Search” (or “Top-right corner search”)
        while (i<=n-1 && j >= 0) {
            if (key == matrix[i][j]) {
                System.out.println("Found At  Index : ("+i+","+j+")");
                return;
            }
            if (key < matrix[i][j]) {
                j--;
            } else {
                i++;
            }
        }
        System.out.println("Not Found!!");
    }
}

// brue force approach :O(n^2)  ;    abv : O(n+m)  