public class part14_stringCompression {

    // func to compress String
    public static String compressString(String str){
        StringBuilder sb = new StringBuilder("");
        for(int i=0; i<=str.length()-1; i++){
            char ch = str.charAt(i);
            int count = 1;
            while (i<=(str.length()-1)-1 && str.charAt(i)==str.charAt(i+1)) {
                count++;
                i++;  //A HUGE MISTAKE!!
            }
            System.out.print(ch);
            // sb.append(ch);  // otherwise itll print twice !!
            if (count > 1) {
                System.out.print(count);
                // sb.append(count);  // otherwise itll print twice !!
            }
        }
        return sb.toString();
    }

    public static void main(String[] args){
        String str = "aaaabcccdd";
        System.out.println(compressString(str));
    }
}