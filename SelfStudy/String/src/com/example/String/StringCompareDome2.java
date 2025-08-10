package com.example.String;

import java.util.Scanner;

public class StringCompareDome2 {
    public static void main(String[] args) {
        String s1 = "abcdefg";
        String s2 = new String("abcdefg");
        String s3 = new String("AbcdefG");
        //比较字符串内容是否相等
        boolean result1 = s1.equals(s2);
        //比较字符串内容是否相等,忽略大小写
        boolean result2 = s1.equalsIgnoreCase(s3);
        System.out.println(result1);
        System.out.println(result2);

        Scanner sc = new Scanner(System.in);
        System.out.println("亲输入一个字符串：");
        String str1 = sc.next();
        String ste2 = "abc";
        System.out.println(str1 == ste2);  //结果为false 原因：键盘录入的字符串是new出来的
        System.out.println(str1.equals(ste2));  //判断字符串是否相等,结果为true
    }
}
