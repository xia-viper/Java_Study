package com.Package.exp;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        String regex = "[1-9]\\d{0,9}";
        Scanner sc = new Scanner(System.in);
        int num = 0;
        System.out.println("请输入一个字符串：");
        String str = sc.nextLine();
        if(!str.matches(regex)){
            System.out.println("输入的字符串格式错误");
        }else{
            System.out.println("输入的字符串格式正确");
           //num = Integer.parseInt(str);   方法一
            for (int i = 0; i < str.length(); i++) {
                int c = str.charAt(i) - '0';
                num = num * 10 + c;
            }
        }
        System.out.println(num + 1);
    }
}
