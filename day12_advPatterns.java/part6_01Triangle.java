public class part6_01Triangle {

    
    // alt Way (strivers approach) : function for -1 trianlge
    public static void zero1Triangle(int n){
        for(int i=0; i<n; i++){
            int start;
            if (i%2 == 0) {  //even row (i = 0,2,4, ...)
                start = 1;
            } else {   //odd row 
                start = 0;
            }
            for(int j=0; j<=i; j++){
                System.out.print(start);
                start = 1 - start;
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        int n = 5;
        // apna clg approach
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                if ((i+j) % 2 == 0) {
                    System.out.print(1);
                } else {
                    System.out.print("0");
                }
            }
            System.out.println();
        }

        
    }
}
