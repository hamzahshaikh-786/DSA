public class part15_removeDuplicates {

    // func to remove duplicates!
    public static void removeDuplicates(String str, int idx, StringBuilder newStr, boolean map[]){
        // base case : 
        if (idx == str.length()) {
            System.out.println(newStr);
            return;
        }

        // kaam : 
        char currChar = str.charAt(idx);
        if (map[currChar - 'a'] == true) {
            // duplicate elemnt found : move to next element
            removeDuplicates(str, idx+1, newStr, map);
        } else {
            // new elemnt found : add true to map; append it to newStr !!
            map[currChar - 'a'] = true;
            newStr.append(currChar); // XX -> newStr = newStr.append(currChar); (adds redundancy)
            removeDuplicates(str, idx+1, newStr, map);
        }
    }

    public static void main(String[] args){
        removeDuplicates("appnnacollege", 0, new StringBuilder(),new boolean[26]);
    }
}
