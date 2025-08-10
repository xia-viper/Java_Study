package com.example.opi;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        //键盘录入
        //nextInt()录入整数
        //nextDouble()录入小数
        //next()录入字符串
        //遇到空格，制表符，回车就停止接受。
//        Scanner sc = new Scanner(System.in);
//        System.out.println("请输入一个整数：");
//        int num1 = sc.nextInt();
//        System.out.println(num1);
//        System.out.println("请输入第二个整数：");
//        int num2 = sc.nextInt();
//        System.out.println(num2);


//        Scanner sc2 = new Scanner(System.in);
//        System.out.println("请输入一段字符串：");
//        String s1 = sc2.next();
//        System.out.println(s1);
//        System.out.println("请输入第二段字符串：");
//        String s2 = sc2.next();
//        System.out.println(s2);

        //nextLine()录入字符串
        //可以录入空格，制表符，回车。
        Scanner sc3 = new Scanner(System.in);
        System.out.println("请输入一段字符串：");
        String s3 = sc3.nextLine();
        System.out.println(s3);
        System.out.println("请输入第二段字符串：");
        String s4 = sc3.nextLine();
        System.out.println(s4);
    }
}
