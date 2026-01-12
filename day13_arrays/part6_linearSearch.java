public class part6_linearSearch {

    // linearserch func for marks
    public static int linearSearch(int marks[], int key){
        for(int i=0; i<marks.length; i++){
            if (marks[i] == key) {
                return i;
            }
        }
        return -1;
    }
    
    // linear serch func for menu
    public static int searchMenu(String menu[], String menuItem){
        for(int i=0; i<menu.length; i++){
            // if (menu[i] == menuItem) {  //Mistake !!
            if (menu[i].equalsIgnoreCase(menuItem)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args){
        // // func call for linearSearch on marks
        // int marks[] = {99, 87, 100, 64, 786, 900, 14};
        // int key = 786;
        // int index = linearSearch(marks, key);


        // func call for serchMenu
        String menu[] = {"Paneer", "Kheeri", "Samosa", "Pizza", "Chat"};
        String menuItem = "Samosa";
        int index = searchMenu(menu, menuItem);
        
        if (index == -1) {
            System.out.println("ITEM NOT FOUND!");
        } else {
            System.out.println("Item found at Index : "+index);
        }
    }
}
