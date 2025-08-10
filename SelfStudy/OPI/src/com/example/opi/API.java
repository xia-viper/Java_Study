package com.example.opi;

import java.util.Scanner;

//API就是别人写好的方法，我们可以直接使用
//Scanner类 Random
public class API {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个小数");
        double num1 = sc.nextDouble();
        System.out.println(num1);
    }
}
