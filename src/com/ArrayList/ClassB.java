package com.ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class ClassB {
    //write a java programme to create arrayList of integers and then add five numbers to it.
    //after that, print out the ArrayList to the console.
    void meth1() {
        ArrayList<Integer> al = new ArrayList<Integer>();
        al.add(11);
        al.add(22);
        al.add(33);
        al.add(44);
        al.add(55);
        System.out.println("Task-1: ");
        System.out.println(al);
    }

    //Write a java program that create an ArrayList of Strings and then prompts the user to enter five Strings.
    // Add each String entered by user to the ArrayList, Finally , print out the ArrayList to Console.
    void meth2() {
        ArrayList<String> al = new ArrayList<String>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the names of your friends: ");
        for (int i = 1; i <= 5; i++) {
            al.add(sc.nextLine());
        }
        System.out.println("\nThis are all your Friends:");
        System.out.println(al);
    }

    //write a java program that creates an arrayList of Integers and then removes all even number from it.
//Finally, print out the merge ArrayList to the console.
    void meth3() {
        ArrayList<Integer> al = new ArrayList<Integer>();
        for (int i = 1; i <= 10; i++) {
            al.add(i);
        }
        System.out.println("Before Removing all even numbers ==> " + al);
        for (int i = 0; i < al.size(); i++) {
            if (al.get(i) % 2 != 0) {
                al.remove(i);
            }
        }
        System.out.println("After removing all even numbers ==> " + al);
    }

    //write a java program that creates two ArrayList of Integers and then merges them into a single ArrayLists.
//Finally, print out the merged ArrayList to the console
    void meth4() {
        ArrayList<Integer> al = new ArrayList<Integer>();
        ArrayList<Integer> al2 = new ArrayList<Integer>();
        for (int i = 1; i <= 10; i++) {
            al.add(i);

        }
        System.out.println("First ArrayList Before Merging ==> " + al);
        for (int i = 11; i <= 20; i++) {
            al2.add(i);
        }
        System.out.println("Second ArrayList Before Merging ==> " + al2);
        ArrayList<Integer> al3 = new ArrayList<Integer>();
        al3.addAll(al);
        al3.addAll(al2);
        System.out.println("\nAfter Merging ==> " + al3);
    }

    public static void main(String[] args) {
        ClassB obj = new ClassB();
        obj.meth2();
    }
}
