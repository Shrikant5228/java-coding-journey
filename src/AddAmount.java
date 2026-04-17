public class AddAmount {

    int Amount =500;

    AddAmount(){
        System.out.println("Balance "+Amount);
    }
    AddAmount(int x){
        System.out.println("Updated Balance "+ (Amount + x));
    }
    public static void main (String[] args){

       AddAmount aobj=new AddAmount();
        AddAmount bobj=new AddAmount(500);

    }


}
