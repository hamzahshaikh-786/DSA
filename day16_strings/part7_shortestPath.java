public class part7_shortestPath {
    public static void main (String[] args){
        String path = "WNEENESENNN";

        int x = 0;
        int y = 0;

        for(int i=0; i<=path.length()-1; i++){
            if (path.charAt(i) == 'N') {
                y++;
            } else if (path.charAt(i) == 'S') {
                y--;
            } else if (path.charAt(i) == 'E') {
                x++;
            } else {
                x--;
            }
        }

        System.out.println("The final Co-ordinates are : (" +x+ "," +y+ ")");

        
        double x2Minusx1_Square = Math.pow(x-0,2); 
        double y2Minusy1_Square = Math.pow(y-0, 2); 
        double displacement = Math.sqrt(x2Minusx1_Square + y2Minusy1_Square);
        System.out.println("The Shortest Path (Displacement) : " +displacement);

    }
}
