import java.math.BigInteger;
import java.util.Arrays;

public class stringMethodPractice {



  public String  makeAbba(String a, String b){
return a+b+b+a;
  }

    public void  checkName(String name) {
       String rev="";

       for (int i=name.length()-1;i>=0;i--){
           rev=rev+name.charAt(i);
       }
if (name.equalsIgnoreCase(rev)){
    System.out.println(name+" is Palendrome");
}else{
    System.out.println(name+" is not Palendrome");

}
    }


    public String makeOutWord(String out, String word) {

      return out.substring(0,2)+word+out.substring(2);

    }
    public String extraEnd(String str) {

      String s=str.substring(str.length()-2);
      return s+s+s;
    }
    public String firstTwo(String str) {
      if(str.length()>=2){
          String s =str.substring(0,2);
          return s;
      }
      return str;
    }


    public String firstHalf(String str) {

      return str.substring(0,str.length()/2);
    }





    public String doubleChar(String str) {
      int j=0;
        String result="";
      for (int i =0;i<=str.length()-1;i++){

           result= result+str.charAt(i)+str.charAt(i);

      }
      return result;
    }

    public int coundCode(String str){
      int count=0;
      for (int i=0;i<=str.length()-1;i++){
         if (str.charAt(i)=='c'&& str.charAt(i+1)=='o'&& str.charAt(i+3)=='e'){
             count++;


         }
      }
      return count;
    }
    public void reverseString(char[] s) {
      String arr[]=new String[s.length];

        int j=0;
        for(int i=s.length-1;i>=0;i--){
            arr[j]= String.valueOf(s[i]);
            j++;
        }
    }
    public String finalString(String s) {

      
return"";
    }



    public int strStr(String haystack, String needle) {
        for (int i = 0; i <= haystack.length() - needle.length(); i++) {
            if (haystack.substring(i, i + needle.length()).equals(needle)) {
                return i;
            }
        }
        return -1;
    }


    public boolean repeatedSubstringPattern(String s) {
        final String ss = s + s;
        System.out.println(ss);
        return ss.substring(1, ss.length() - 1).contains(s);



    }
        static void main(String[] args) {
       stringMethodPractice obj=new stringMethodPractice();
//       String result= obj.makeAbba("hi","bye");
//       System.out.println(result);
//
//       obj.checkName("madam");


//        String result=obj.makeOutWord("[[]]","shnt");
//       System.out.println(result);


            boolean result=  obj.repeatedSubstringPattern("abac");
        System.out.println(result);

    }
}
