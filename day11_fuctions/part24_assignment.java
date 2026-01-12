public class part24_assignment {

    // q2
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    // q3
    public static void isPalindrome(int n) {
        int n_copy = n;

        int result = 0;
        while (n > 0) {
            int rem = n % 10;
            result = result * 10 + rem;
            n /= 10;
        }
        // System.out.println(result);
        if (result == n_copy) {
            System.out.println("Yes , Palindrome!");
        } else {
            System.out.println("No , NOt Palindrome!");
        }
    }
    // alt way :
    // // 3. func to chk palindrome or not (Using String !!!) :
    // public static void isPalindrome(int n) {
    //     int ogNum = n;
    //     String revNum ="";
    //     while (n > 0) {
    //         int lastDig = n % 10;
    //         n /= 10;
    //         revNum += lastDig;
    //     }
    //     if (Integer.toString(ogNum).equals(revNum)) {  //see arefullly 
    //     System.out.println("Palindrome");
    //     } else {
    //         System.out.println("Not Palndrome!");
    //     }
    // }


    public static void main(String[] args) {
        // // q2
        // int[] testNumbers = {1, 2, 3, -0, 786, -7, -4, 8, 0};

        // for(int num : testNumbers){
        // System.out.println("is " + num + " even ? --> " + isEven(num));
        // }

        // // Alt way. func to chk even with test code :
        // int testArr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 786 };
        // System.out.println("Test i/p results: ");
        // for (int i = 0; i < testArr.length; i++) {
        //     System.out.println(testArr[i] + ":" + isEven(testArr[i]));
        // }


        // // q3
        // isPalindrome(121);

        // q4
        System.out.println(Math.min(786, 675));
        System.out.println(Math.max(786, 675));

        System.out.println(Math.pow(2, 3));
        System.out.println(Math.sqrt(49));

        // no such fnction!!
        // System.out.println(Math.avg(12, 23, 33));
        System.out.println(Math.abs(-78));

        System.out.println(Math.random());
        System.out.println(Math.random()*101);
        System.out.println((int)(Math.random()*101));
        // (use brckets propely in last one)


        // // q5 - sum of diigits of a number
        // int n = 786;
        // int sum = 0;
        // while (n > 0) {
        //     int lastDigit = n % 10;
        //     sum += lastDigit;
        //     n = n / 10;
        // }
        // System.out.println(sum);

    }
}
