import java.util.*;

class ClassA {

        static Scanner sc=new Scanner(System.in);
        int meth1(int a , String data){

            System.out.println("Print a value: "+a);
            System.out.println("Print data value: "+data);

            return a;
        }
        String meht2(int x, int y){
            System.out.println("Print x value: "+x);
            System.out.println("Print y value: "+y);
            System.out.println("enter value for data");

            return sc.nextLine();
        }
        int meth3(int i){

System.out.println("Print i value: "+i);
            System.out.println("enter value for a");

            return Integer.parseInt(sc.nextLine());
        }
        public static void main(String[] args){
            ClassA aobj=new ClassA();
            System.out.println("enter value for i");
            int i=Integer.parseInt(sc.nextLine());



            System.out.println("enter value for x");
            int x=Integer.parseInt(sc.nextLine());

            System.out.println("enter value for y");
            int y=Integer.parseInt(sc.nextLine());

int result= aobj.meth1(aobj.meth3(i), aobj.meht2(x,y));

System.out.println(result);
        }
    }
