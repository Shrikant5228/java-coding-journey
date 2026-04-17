import java.util.Scanner;
//taskk
public class onlineShopping {
    Scanner sc=new Scanner(System.in);
    void meth1(){
        int price=0;
        int customer=5;
        for(int i=1; i<=customer; i++){
            System.out.println("Enter the ProductType for Product"+i+" (1-Electronics, 2-Clothing, 3-Groceries)");
            int choice=Integer.parseInt(sc.nextLine());
            switch(choice){
                case 1:
                    System.out.println("Enter Price For Product :"+i);
                    price=Integer.parseInt(sc.nextLine());

                    price=(price-(15*price)/100);

                    System.out.println("Total bill :"+price);
                    if(price>2000) {
                        System.out.println("Congratilations you got addditional 5% Discount");

                        System.out.println("Final bill after discount for Product "+i+" :" + (price - (price * 5) / 100));
                    }
                    break;

                case 2:
                    System.out.println("Enter Price For Product :"+i);
                    price=Integer.parseInt(sc.nextLine());

                    price=(price-(20*price)/100);

                    System.out.println("Total bill :"+price);
                    if(price>2000) {
                        System.out.println("Congratilations you got addditional 5% Discount");

                        System.out.println("Final bill after discount for Product "+i+" :" + (price - (price * 5) / 100));
                    }
                    break;
                case 3:
                    System.out.println("Enter Price For Product :"+i);
                    price=Integer.parseInt(sc.nextLine());

                    price=(price-(5*price)/100);

                    System.out.println("Total bill :"+price);
                    if(price>2000) {
                        System.out.println("Congratilations you got addditional 5% Discount");

                        System.out.println("Final bill after discount for Product "+i+" :" + (price - (price * 5) / 100));
                    }
                    break;
                default:
                    System.out.println("Not valid input");
                    System.exit(0);
                    break;
            }


        }

    }

    static void main() {
        new onlineShopping().meth1();
    }
}
