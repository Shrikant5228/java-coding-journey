package com.Vector;

public class Student {
    public Student() {

    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentBranch() {
        return studentBranch;
    }

    public int getStudentMarks() {
        return studentMarks;
    }

    String studentName;
    String studentBranch;
    int studentMarks;

    public Student(String studentName, String studentBranch, int studentMarks) {
        this.studentName = studentName;
        this.studentBranch = studentBranch;
        this.studentMarks = studentMarks;
    }
    public String toString(){


        if(this.studentMarks>=65){
        return studentName +" =====> "+studentMarks;
        }
        return null;
    }
}
