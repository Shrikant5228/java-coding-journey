package com.Vector.Task;
import java.util.ArrayList;
import java.util.Vector;
public class ClassB {

    Vector<ClassA> meth1(ArrayList<Object>al){
        Vector<Object> v=new Vector<Object>(al);
        return new Vector<ClassA>(v);
    }

    public static void main(String[] args) {
     ArrayList<Object> al=new ArrayList<Object>();
     al.add(new ClassA("jay",1,"cse"));
        al.add(new ClassA("mam",2,"cse"));
        al.add(new ClassA("BOB",3,"cse"));
        al.add(new ClassA("ANNA",4,"cse"));
        al.add(new ClassA("jai",5,"cse"));




    }
}
