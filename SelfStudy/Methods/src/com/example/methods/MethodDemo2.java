package com.example.methods;

public class MethodDemo2 {
    public static int sum(int a,int b){
        return a+b;
    }
    public static void getSum(int num1, int num2){
        int result = num1 + num2;
        System.out.println(result);
    }
    public static void main(String[] args) {
        int sum = sum(1, 2);
        System.out.println(sum);
        getSum(10,25);
        getSum(10,125);
    }
}
