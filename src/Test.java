import java.util.Arrays;
import java.util.Scanner;

public class Test {
//    Problem Statement –
//    A chocolate factory is packing chocolates into the packets.
//    The chocolate packets here represent an array  of N number of integer values.
//    The task is to find the empty packets(0) of chocolate and push it to the end of the conveyor belt(array).

//    Example 1 :
//    N=8 and arr = [4,5,0,1,9,0,5,0].
//    There are 3 empty packets in the given set. These 3 empty packets represented as O should be pushed towards the end of the array
//    Input :8  – Value of N
//         [4,5,0,1,9,0,5,0] – Element of arr[O] to arr[N-1],While input each element is separated by newline
//    Output:4 5 1 9 5 0 0 0
//
//    Example 2:
//    Input:6 — Value of N.
//          [6,0,1,8,0,2] – Element of arr[0] to arr[N-1], While input each element is separated by newline
//    Output:6 1 8 2 0 0


    void meth1(int n, int[] arr){

        int count=0;
        for (int i = 0; i <n ; i++) {
            if (arr[i]!=0){
                arr[count++]=arr[i];
            }
        }
        for (int i = count; i < n; i++) {
            arr[i]=0;
        }

        for (int data: arr){
            System.out.print(data);
        }
    }

    //Plaindrome
void meth2(int n){
    int temp=0;
    int rev=0;
    int originl=n;
        while(n>0){
           temp=  n%10;
           rev= rev*10 +temp;
           n=n/10;
        }
        if (originl==rev){
            System.out.println("it is Palindrome");
        }else{
    System.out.println("it is not a Palindrome");}
        System.out.println(rev);
}

//Reverse String using String Builder
void meth3(StringBuilder str){
        str.reverse();
        System.out.println(str);
}

//Reverse the String
void meth4(String str){
        String rev="";
        int count = 0;
    for (int i = str.length()-1; i >=0 ; i--) {
        rev+=str.charAt(i);
        count++;
    }
    System.out.println(rev);
}

//Prime Number
void meth5(int n){
boolean isPrime=true;
if (n<=1){
    isPrime=false;
}
    for (int i = 2; i <n; i++) {
        if(n%i==0){
            isPrime=false;
            break;
        }
    }
    System.out.println(isPrime?"is Prime":"not Prime");
}

//Fibonacci Series
void meth6(int n){
        int a=0;
        int b=1;
    for (int i = 2; i <=n ; i++) {
        int c= a+b;
        a=b;
        b=c;
        System.out.println(c);

    }
}
//Largest Element in Array
void meth7(){
        int arr[]={11,22,33,44,12};
       int max=arr[0];
    for (int i = 1; i < arr.length; i++) {
        if (arr[i]>max){
            max=arr[i];
        }
    }
    System.out.println(max);
}
//Reverse each word
void meth8() {
    String str = "hello world";
    String arr[]=str.split(" ");
    for (String word: arr){
        String rev="";

        for (int i = word.length()-1; i >= 0; i--) {
            rev+=word.charAt(i);

        }
        System.out.print(rev+" ");


    }
}
//Anagram
void meth9(){
  String s1="listen";
  String s2="silent";
  char arr1[]=s1.toCharArray();
    char arr2[]=s2.toCharArray();

    Arrays.sort(arr1);
    Arrays.sort(arr2);

    if (Arrays.equals(arr1,arr2)){
        System.out.println("It is a Anagram");
    }
    else{
        System.out.println("It is not an Anagram");
    }

    }
//remove duplicate
    void meth10(){
        String str="programmme";
        String result="";
        for (int i = 0; i <str.length() ; i++) {
            char ch=str.charAt(i);
            if(result.indexOf(ch)==-1){
                result+=ch;
            }
        }

        System.out.println(result);
    }

    //Palimdrome String
    void meth11(){
        String s="madama";
        String news = "";
        int count=0;
        for (int i = s.length()-1; i >=0 ; i--) {
           news+=s.charAt(i);
        }
        if (news.equalsIgnoreCase(s)){
            System.out.println("It is a Palimdrome");
        }
        else {
            System.out.println("It is not a Palimdrome");
        }
    }

//Remove duplicate array
    void meth12() {
        String arr[]= new String[]{"w","e","e","e","e"};
        String arr1[]=new String[arr.length];

        int count =0;
        for (int i = 0; i < arr.length; i++) {
            boolean isDuplicate=false;
            for (int j = 0; j < count; j++) {
                if (arr[i].equalsIgnoreCase(arr1[j])){
                    isDuplicate=true;
                    break;
                }
            }
            if (!isDuplicate){
                arr1[count]=arr[i];
                count++;
            }
        }
        for (int i = 0; i < count; i++) {
            System.out.print(arr1[i]);
        }
    }
    public static void main(String[] args) {
      Test obj =new Test();

//      System.out.println("Welcome to the Prep talk \n");
//     Scanner sc=new Scanner(System.in);
//     int n= Integer.parseInt(sc.nextLine());
//       int arr[]=new int[n];
//        for (int i = 0; i < n; i++) {
//            arr[i]=Integer.parseInt(sc.nextLine());
//
//        }
//        obj.meth1(n,arr);

//        obj.meth2(123);

//        obj.meth3(new StringBuilder("hello"));

//        obj.meth4("hello");

//        obj.meth5(8);

//        obj.meth6(6);

//        obj.meth7();

//    obj.meth8();

//        obj.meth9();
//        obj.meth10();

//    obj.meth11();

    obj.meth12();

    }


}
