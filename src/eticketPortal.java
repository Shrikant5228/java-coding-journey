import java.util.Arrays;
import java.util.Scanner;

public class eticketPortal {

   Scanner sc=new Scanner(System.in);
    void ticket(){
        System.out.println("---Welcome to Cylender Arena----");
        System.out.println("Select the Brand you want ");
        String brand=sc.nextLine();
        System.out.println("Quantity of Cylinders you want ");
        String name[]=new String[Integer.parseInt(sc.nextLine())];
        System.out.println("Only One cylinder is allowed to per user so enter the name of user getting cylinder");
        for (int i=0; i<= name.length-1;i++){
            name[i]=sc.nextLine();
        }
        System.out.println(Arrays.toString(name)+"has  came for booking");
        System.out.println("Enter the size of Cylenger in kg");
        double size=Double.parseDouble(sc.nextLine());
        for ( String data:name)
            System.out.println(data+" has book cylinder of size "+size+"kg and the brand is " + brand);




    }

    static void main(String[] args) {
        new eticketPortal().ticket();
        new eticketPortal();
    }
}
