package com.Abstraction;

import java.util.Scanner;

public abstract class ClassB {

     abstract  int  method2();


    static int mmethod() {
        System.out.println("Hello! I am a non abstract method in an abstract class");

        return 0;
    }

    void method1(){
        System.out.println("Hello! I am a non abstract method in an abstract class");
    }
    static void ImplementedInterfaceNames(Object o){
        Class[] theInterfaces = o.getClass().getInterfaces();
        for (int i = 0; i < theInterfaces.length; i++){
            String interfaceName = theInterfaces[i].getName();
            System.out.println(interfaceName);
        }
    }
    public static void main(String []args){
        ClassA my_calculator = new ClassA();
        System.out.print("I implemented: ");
        ImplementedInterfaceNames(my_calculator);
        Scanner sc = new Scanner(System.in);
        System.out.print("enter");

        int n = sc.nextInt();
        System.out.print("hi :"+my_calculator.divisor_sum(n) + "\n");
        sc.close();
    }

}
