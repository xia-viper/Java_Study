package com.example.String;


import java.util.Scanner;

//实现字符串的翻转
public class StringTest5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串：");
        String str =sc.next();
        String str1 = reverser(str);
        System.out.println(str1);

    }

    public static String reverser(String str){
        String result = "";
        //反向遍历字符串
        for (int i = str.length() - 1; i >= 0; i--) {
            char c = str.charAt(i);
            result += c;
        }
        return result;
    }
}
