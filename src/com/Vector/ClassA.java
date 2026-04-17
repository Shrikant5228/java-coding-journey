package com.Vector;
import java.util.Vector;
public class ClassA {


  void student_sort(){
     Vector<Student> v = new Vector<Student>();
v.add(new Student("jay","CSE",70));
        v.add(new Student("JAGDISH","MBA",54));
        v.add(new Student("SHRIKANT","MECHANICAL",54));
        v.add(new Student("jimbe","CSE",84));
for (Student s: v){
    if(s.getStudentMarks()>=65){
        System.out.println(s.getStudentName() +" "+s.getStudentMarks());
    }
}

    }

    public static void main(String[] args) {
      ClassA obj =new ClassA();
      obj.student_sort();
    }
}
