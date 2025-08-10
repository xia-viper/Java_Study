package com.example.String;

import java.util.Scanner;

//链式编程
public class StringBuilderDome2 {
    public static void main(String[] args) {
        //链式编程：当我们在调用一个方法的时候，不需要接受他的结果，可以继续调用其他用方法
        int len = getString().replace('a','q').length();
        System.out.println(len);
        System.out.println("======================");
        StringBuilder sb = new StringBuilder();
        sb.append("hello").append("world").append("java");
        String str = sb.toString();
        System.out.println(str);
    }

    public static String getString(){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串：");
        String str = sc.nextLine();
        return str;
    }
}
