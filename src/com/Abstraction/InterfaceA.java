package com.Abstraction;

public interface InterfaceA {

    void meth1();
    int divisor_sum(int n);
    default void meth2(){
        System.out.println("InterfaceA-dafault-meth2()");
    }

    static void meth4(){
        System.out.println("InterfaceA-Static-meth4()");
    }

   static void main(String[] args) {
        InterfaceA.meth4();
    }
}
