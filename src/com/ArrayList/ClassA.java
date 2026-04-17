package com.ArrayList;
import java.util.ArrayList;
import java.util.Iterator;

public class ClassA {
    ArrayList<Student> meth1(ArrayList<String> all,boolean arr[],ArrayList<Integer> al2){
        System.out.println("Task-1: Print all element present in all in reverse order");
        for (int i = all.size()-1; i >=0; i--) {
            System.out.print(all.get(i)+" \n");
        }
        System.out.println("\nTask-2: use for-eachLoop tp print the data in arr");
        for(boolean data:arr){
            System.out.print(data+ " "+"\n");
        }
        System.out.println("\nTask-3: pass all the elements in present in al2 into another" +
                " array list in a reverse order and print new array list ");
        ArrayList<Integer> al5=new ArrayList<Integer>();

        for (int i = al2.size()-1; i >=0; i--) {
            System.out.print(al5.add(al2.get(i))+" \n");
        }
        System.out.println("");
        ArrayList<Student> al=new ArrayList<Student>();
        al.add(new Student("raju","CSE",123));
//      Iterator<Student> el =al.iterator();
//      while(el.hasNext()){
//          System.out.println("\n" +el.next());
//      }
        return al;

    }
    public static void main(String[] args) {
ClassA aobj=new ClassA();
ArrayList<String> al3= new ArrayList<String>();
al3.add("aaa");
al3.add("bbb");
al3.add("ccc");
al3.add("ddd");

boolean arr[]= new boolean[]{true, false,true,false};
ArrayList<Integer> al4=new ArrayList<Integer>();
        al4.add(11);
        al4.add(22);
        al4.add(33);
        al4.add(44);
        al4.add(55);

        ArrayList<Student> stobj= aobj.meth1(al3,arr,al4);

        System.out.println("Task-4 : print only Student name & marks from the data which is returned by meth1");
        System.out.println(stobj);
    }
}


