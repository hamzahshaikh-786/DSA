public class part14_tilingProblem {

    // func for tiling problem
    public static int tilingProblem(int n){
        // base case : 
        if (n == 0 || n == 1) {
            return 1;
        }

        // kaam (includes recursive call) : 
        // 2 choices : vertical OR horizontal
        // vertical
        int choice1 = tilingProblem(n-1);

        // horizontal
        int choice2 = tilingProblem(n-2);

        return choice1 + choice2;

    }

    public static void main(String[] args){
        System.out.println(tilingProblem(4));
    }
}
