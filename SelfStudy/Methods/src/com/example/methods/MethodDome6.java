package com.example.methods;

public class MethodDome6 {
    //方法的重载：在同一个类里方法名相同的情况下，参数列表不同（参数类型不同，参数个数不同），与返回值无关
    public static int sum(int a, int b){
        return a+b;
    }
    public static int sum(int a, int b, int c){
        return a+b+c;
    }
    public static double sum(double a, double b){
        return a+b;
    }

    public static void main(String[] args) {
        int sum1 = sum(10, 20);
        int sum2 = sum(10, 20, 30);
        double sum3 = sum(10.0, 20.0);
        System.out.println(sum1);
        System.out.println(sum2);
        System.out.println(sum3);
    }
}
