import java.util.Scanner;

public class ClassB {

    void meth1(boolean isAfternoon ,int time ,int plates,String menu){

        if(isAfternoon){
            if(time > 6 && time < 8){
                System.out.println("There is time for Lunch Make Breakfast for now");
            }else{
                switch (menu){

                    case "RajmaChawal":
                        while (plates > 0) {

                            do {
                                for (;;) {
                                    System.out.println("Cooking RajmaChawal");
                                    plates--;
                                   break;
                                }
                            } while (plates > 1);

                        }
                        break;


                    case "choleBHature":
                        System.out.println("CholeBhature is alredy ready");

                        break;
                    case "Poha":
                        System.out.println("Poha is alredy ready");

                        break;


                }
            }
        }

    }

    public static void main(String[] args) {

ClassB bobj = new ClassB();
bobj.meth1(true,12,3,"RajmaChawal");
    }

}


