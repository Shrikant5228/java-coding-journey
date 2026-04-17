public class BankAccount {

    static String bankname="";


    static {
bankname="Default Bank";
System.out.println(bankname);
    }
    static void setBankname(String name){
bankname=name;
    }
    BankAccount(String accountHolderNam,int balance){

    }
       void displayAcountinfo(){

        }
    public  static void main() {
        setBankname("default Bank");

    }
}
