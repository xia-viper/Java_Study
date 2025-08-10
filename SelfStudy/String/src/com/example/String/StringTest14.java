package com.example.String;

import java.util.Scanner;

//计算数字字符串的乘积
public class StringTest14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数字字符串");
        String str1 =sc.next();
        System.out.println("请输入第二个数字字符串");
        String str2 =sc.next();
        //把字符串转化成字符数组
        char[] Str1 = str1.toCharArray();
        char[] Str2 = str2.toCharArray();
        int sum1 = 0;
        int sum2 = 0;
        for(int i = 0; i < Str1.length; i++) {
            char c = Str1[i];
            //把字符转换为数字
            int num1 = c - 48;
            //把每一位数字累加
            sum1 = num1 + sum1 * 10;
         }

            for(int j = 0; j < Str2.length; j++) {
                char c2 = Str2[j];
                int num2 = c2 - 48;
                sum2 = num2 + sum2 * 10;
            }
        int result = sum1 * sum2;
        System.out.println("两个数字字符串的乘积为：" + result);
    }
}
