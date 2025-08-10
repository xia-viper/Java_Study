package com.example.methods;

public class MethodDome4 {
    public static int getSum(int a, int b, int c) {
        int sum =  a + b + c;
        return sum;
    }

    public static void main(String[] args) {
        int sum1 = getSum(10, 20, 30);
        int sum2 = getSum(19, 60, 30);
        int sum3 = getSum(10, 560, 35);
        int sum4 = getSum(18, 26, 35);
        int sum = sum1 + sum2 + sum3 + sum4;
        System.out.println(sum);
    }
}
