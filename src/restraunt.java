import java.util.Scanner;
// task-core java
public class restraunt {
 Scanner sc=new Scanner(System.in);
    void meth1(){
        int price=0;
        int customer=5;
        int finalprice=0;
        for(int i=1; i<=customer; i++){
            System.out.println("Enter the cetegory for customer"+i+" (1-Starter, 2-Main, 3-Dessert)");
            int choice=Integer.parseInt(sc.nextLine());
            switch(choice){
                case 1:
                    price=100;
                    break;

                case 2:
                    price=200;

                    break;
                case 3:
                    price=150;

                    break;
                default:
System.out.println("Not valid input");
break;
            }

            finalprice+=price;

        }
        System.out.println("Total bill"+finalprice);
if(finalprice>500)
    System.out.println("Final bill after discount :"+(finalprice-(finalprice*10)/100));

    }
    static void main(String[] args) {
new restraunt().meth1();
    }
}
