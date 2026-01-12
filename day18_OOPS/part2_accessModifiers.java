public class part2_accessModifiers {
    public static void main(String[] args){
        bankAccount bnkAcc = new bankAccount();  //created obj called "bnkAcc"!!

        System.out.println(bnkAcc.username);    //username accessible
        // System.out.println(bnkAcc.password); //password inaccessible
        bnkAcc.setPassword("Hamzah");       // setPassword() accessible
        // System.out.println(bnkAcc.password); // again inaccessible!

    }    
}

class bankAccount{
    public String username;
    private String password;
    public void setPassword(String pwd){
        password = pwd;
    }

}