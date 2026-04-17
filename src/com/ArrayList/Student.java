package com.ArrayList;

public class Student {


    String studentName;
    String studentBranch;
    int studentMarks;

    public Student(String studentName, String studentBranch, int studentMarks) {
        this.studentName = studentName;
        this.studentBranch = studentBranch;
        this.studentMarks = studentMarks;
    }
    public String toString(){
        return studentName +" =====> "+studentMarks;
    }
}
