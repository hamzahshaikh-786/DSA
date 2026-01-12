public class part6_palindomeOrNot {
    public static void main(String[] args){

        // My BruteForce Approach : 

        // String str = "racecar";
        // String strReverse = "";
        // for (int i = str.length()-1; i >= 0 ; i--) {
        //     strReverse += str.charAt(i); 
        // }
        // System.out.println(strReverse);
        // // cheked(by capitalziing the first letter) : reverse Successful !!

        // if (str.equals(strReverse)) {
        //     System.out.println("Yes, A Palindrome!!");
        // } else {
        // System.out.println("No, NOT a Palindrome!!");
        // }


        // Apna clg Approach : 

        String str = "racecar";
        int n = str.length();
        boolean isPalindrome = true;
        for(int i=0; i<n/2; i++){
            if (str.charAt(i) != str.charAt(n-i-1)) {
                isPalindrome = false;   
            }
        }

        if (isPalindrome) {
            System.out.println("Yes, a Plaindrome !!");
        } else {
            System.out.println("NO, Not a Palindrome !!");
        }

    }
    
}