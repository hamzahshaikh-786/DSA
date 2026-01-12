public class part9_switch {
    public static void main(String[] args){
        String str = "Hamzah";
        switch (str) {
            case "Hamzah": System.out.println("Hamzah is there!");
            break;
        
            case " Hamzah" : System.out.println("HAmzah with space");
            break;

            case "hamzah" : System.out.println("small h hamzah is there!!");
            break;

            default: System.out.println("Hamzah is Absent");
        }
    }
}
