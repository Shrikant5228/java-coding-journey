public class Algorithm {

    //Happy Number
    int num;
    int num1;
//incomplete
    public boolean isHappy(int n) {

        while(n>=2){
            num1=  n/10;

            num=  n%10;
           int num3 =((num* num)+(num1*num1));
            System.out.println(num3);

            n=  num3;
           if (n==1){
               return true;
           }
        }
        return false;


    }


    //Base 7

    public String convertToBase7(int num) {

String result="";
boolean isNegative=num<0;
num=Math.abs(num);
while(num !=0){

    num1 = num%7;
    result=num1+result;
    num=num/7;
}
if (isNegative)
    result="-"+result;
        return "";
    }


    public int fib(int n) {
       int num1=1;
       int a=0;
       int b=1;
        for(int i =n-1; i<=n-2; i--){
int c=a+b;
a=b;
b=c;
        }
        return b;
    }

        public static  void main(String[] args) {
       new Algorithm().fib(4);

    }
    }
