import java.util.Scanner;
//Encapsulation

public class ClassD {
  Scanner sc =new Scanner(System.in);
    void meth1(){
      ClassC cobj =new ClassC();
        System.out.println("Enter employee name ");
        cobj.setEmpName(sc.nextLine());

        System.out.println("Enter employee Salary ");
        cobj.setEmpSal(Integer.parseInt(sc.nextLine()));

        System.out.println("Enter employee Experience ");
        cobj.setEmpExp(Integer.parseInt(sc.nextLine()));

System.out.println("----------Employee Details----------\n");
        System.out.println("Employee name : "+cobj.getEmpName());
      System.out.println("Salary :" +cobj.getEmpSal() );
      System.out.println("Experience :"+cobj.getEmpExp());



    }

    static void main(String[] args) {
        new ClassD().meth1();
    }
}
