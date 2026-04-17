import java.util.*;

class Solution {


   static int x=20;

   static int meth1(){
       System.out.println("Meth1() called");
       return 100;
   }
   static {
       System.out.println("Static block executed");

   }

    public static void main(String[] args) {
        System.out.println("main() called");

    }
}
