package com.Abstraction;

public class ClassA  {


    public int divisor_sum(int n){
        int sum=0;
        int sum1=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                sum += i;
                System.out.println(sum);
            }
        }
        System.out.println(sum);

        return sum;
    }


    public static void main(String[] args) {
        ClassA objB = new ClassA();
        objB.divisor_sum(6);

    }
}
