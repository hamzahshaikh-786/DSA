public class part12_stringBuilder {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("");
        for(char ch='a'; ch<='z'; ch++){
            sb.append(ch);
        }
        System.out.println(sb);
        System.out.println(sb.length());

        // T.C. : O(26) 
        // (previously it was : O(n^2) i.e. alphabets:26(n)*(m)for copying previous string )
    }
}
