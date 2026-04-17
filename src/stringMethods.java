import java.util.Arrays;
import java.util.Scanner;

public class stringMethods {

  Scanner sc= new Scanner(System.in);
  void meth1(){
      System.out.println("meth1 called");


      String s1="Java";
        String s2=new String("Java");
        String s3="Java";
        String s4=new String("Java");

      System.out.println("-----equals--------");

      System.out.println(s1.equals(s2));
      System.out.println(s2.equals(s4));
      System.out.println(s3.equals("java"));
      System.out.println(s3.equalsIgnoreCase("java"));


      System.out.println("java".equals("java"));
      System.out.println("java".equals("Java"));
      System.out.println("java".equals(new String("Java")));
//
      System.out.println(new String("java").equals(new String("java")));
//
      System.out.println("-----------");
//
      System.out.println(s1==s2);
      System.out.println(s1==s3);
      System.out.println(s2==s4);
      System.out.println(s1=="Java");
      System.out.println(s4==new String("Java"));
      System.out.println(s1==s2);
   System.out.println("Java"=="Java");
      System.out.println(new String("Java")==new String("Java"));







  }

  void meth2(){
//      System.out.println("----------------String Class method-----");
//      String s1="Java";
//
//      System.out.println("s1 :"+ s1);
//      System.out.println("length() :"+ s1.length());
//      System.out.println("concat() :"+ s1.concat(" is awesome"));
//      System.out.println("s1 :"+ s1);
////
//      System.out.println("concat() :"+ s1.concat("is awesome").length());
//      System.out.println("charAt() :"+ s1.charAt(0));
//      System.out.println("charAt() :"+ s1.charAt(s1.length()-1));

//      System.out.println("enter gender");
//
//      char gender=sc.nextLine().charAt(0);
//
//      switch (gender){
//          case 'F','f':
//              System.out.println("female");
//              break;
//          case 'm','M':
//              System.out.println("female");
//              break;
//          default:
//              break;
//      }

//
//      System.out.println("Startwith() :"+s1.startsWith("ja"));
//      String s2="Java is Awesome";
////
//      System.out.println("tolowercase() :"+s2.toLowerCase());
////
//      System.out.println("tp uppercase() :"+s2.toUpperCase());
//      System.out.println("s2 :"+s2);
//
//      System.out.println("substring() :"+s2.substring(9,11));
//      System.out.println("substring() :"+s2.substring(3,9));
////
////
//      System.out.println("replace()"+s2.replace('a','A'));
//      System.out.println("s2 :"+s2);
////
//      String s3=" Hello World ";
//      System.out.println(s3.length());
//      System.out.println("trim() :"+s3.trim());
////
//      System.out.println("indexofjjjjjjj() :"+s3.indexOf('o'));
//      System.out.println("lastindexof() :"+s3.lastIndexOf('o'));
////
//      String s4="13-March-2026";
////
//      String arr1[]=s4.split("-");
//      System.out.println(Arrays.toString(arr1));
//
//      System.out.println(Arrays.toString(s4.split("")));
////
//      for (String data: arr1){
//          if (data.equalsIgnoreCase("March")){
//              System.out.println("march");
//          }
//      }
////
//      String s5="ABCDE";
////
//      byte arr2[]=s5.getBytes();
////
//      for (byte b:arr2){
//          System.out.print(b+" ");
//
//      }
//      System.out.println();
//
//      for (byte b:arr2){
//          System.out.print((char)b+" ");
//
//      }
////
//      System.out.println("\n"+"A".compareTo("D"));
//      System.out.println(s5.compareTo(s2));
//      System.out.println("A".compareTo("A"));
//

      String words[]= {"leeeet","code"};
char x='e';

String result[]=new String[words.length];
      for(int i=0; i<=words.length-1;i++){
          int count=0;

          String word=words[i];
          for (int j=0 ;j<=word.length()-1; j++){
              if (word.charAt(j)==Character.toLowerCase(x)){

count++;

              }

          }
             result[i]=String.valueOf(count);
      }
       System.out.println(Arrays.toString(result));



  }

    public int lengthOfLastWord(String s) {
String arr[]=s.split(" ");

String ss=arr[arr.length-1];
System.out.println(ss.length());





return 0;
    }
    public void moveZeroes(int[] nums) {
int j=0;
int zero=0;
      for(int i=0;i<= nums.length-1;i++) {
          if (nums[i] != 0) {
              nums[j] = nums[i];
j++;
          }

      }
while (j<= nums.length-1)
{
    nums[j]=0;
    j++;
}
        System.out.println(Arrays.toString(nums));

//        nums=temp;
    }



    public String reverseWords(String s) {
        String arr[]=s.split(" ");
        for(int i=0;i<=arr.length-1;i++){
            arr[i]=new StringBuilder(arr[i]).reverse().toString();
        }
        System.out.println(String.join(" ",arr));
        return s;
    }

    static void main(String[] args) {
stringMethods obj=new stringMethods();
//        obj.meth1();
int arr[]={0,1,0,3,12};
obj.reverseWords("Let's take LeetCode contest");
    }
}
