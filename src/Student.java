import java.util.Scanner;
//task
public  class Student {
   Scanner sc=new Scanner(System.in);
  void classRomm(){
      int marks=0;
      char grade;
      String word="";
      for (int i=1;i<=4;i++){
          System.out.println("Enter Marks for Student "+i+" :");
          marks=Integer.parseInt(sc.nextLine());
         if (marks>=90){
             grade='A';
             switch (grade){
                 case 'A':
                     word="Excellent";
                     break;
                 case 'B':
                     word="Good";
                     break;
                 case 'C':
                     word="Average";
                     break;
                 case 'D':
                     word="Needs Improvement";
                     break;

             }

             System.out.println("your Grade: "+grade+"-"+word);

         } else if (marks>=75) {
             grade='B';
             switch (grade){
                 case 'A':
                     word="Excellent";
                     break;
                 case 'B':
                     word="Good";
                     break;
                 case 'C':
                     word="Average";
                     break;
                 case 'D':
                     word="Needs Improvement";
                     break;

             }

             System.out.println("your Grade: "+grade+"-"+word);


         }else if (marks>=60) {
             grade='C';
             switch (grade){
                 case 'A':
                     word="Excellent";
                     break;
                 case 'B':
                     word="Good";
                     break;
                 case 'C':
                     word="Average";
                     break;
                 case 'D':
                     word="Needs Improvement";
                     break;

             }

             System.out.println("your Grade: "+grade+"-"+word);


         }else{
             grade='D';
             switch (grade){
                 case 'A':
                     word="Excellent";
                     break;
                 case 'B':
                     word="Good";
                     break;
                 case 'C':
                     word="Average";
                     break;
                 case 'D':
                     word="Needs Improvement";
                     break;

             }

             System.out.println("your Grade: "+grade+"-"+word);

         }

      }
  }
public static void main(String[] args){
   Student aobj =new Student();
aobj.classRomm();     }
}


