package com.Package.exp;

import java.util.Scanner;

public class Dome5 {
    public static void main(String[] args) {
        //键盘录入
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串：");
//        String str = sc.nextLine();
//        System.out.println(str);
        String line = sc.nextLine();  //nextLine()方法可以接收空格,换行符
        System.out.println(line);
        System.out.println("请输入一个小数：");
        Double d = Double.parseDouble(sc.nextLine());
        System.out.println(d + 1);

    }
}
