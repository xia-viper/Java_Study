package com.example.String;

import java.util.Scanner;


//StringBuilder的使用场景
//1.字符串的拼接
//2.字符串的反转
public class StringBuilderTest1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串：");
        String str = sc.next();

        StringBuilder sb1 = new StringBuilder();
        sb1.append(str);
        sb1.reverse();
        //String result = new StringBUilder().append(str).reverse().toString();
        System.out.println(sb1);
        if(str.equals(sb1.toString())){
            System.out.println("是回文数");
        }else{
            System.out.println("不是回文数");
        }
    }
}
