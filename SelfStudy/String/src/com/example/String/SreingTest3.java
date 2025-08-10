package com.example.String;

import java.util.Scanner;

//统计字符串中的大写字母，小写字母，数字，其他字符的个数
public class SreingTest3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串：");
        String str = sc.next();
        int Uppercount = 0;
        int Lowercount = 0;
        int Numcount = 0;
        int othercount = 0;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            System.out.print(c + "");
            if(c >= 'A' && c <= 'Z'){
                Uppercount++;
            }else if(c >= 'a' && c <= 'z'){
                Lowercount++;
            }else if(c >= '0' && c <= '9'){
                Numcount++;
            }else{
                othercount++;
            }
        }
        System.out.println();
        System.out.println("大写字母有" + Uppercount + "个");
        System.out.println("小写字母有" + Lowercount + "个");
        System.out.println("数字有" + Numcount + "个");
        System.out.println("其他字符有" + othercount + "个");
    }
}
