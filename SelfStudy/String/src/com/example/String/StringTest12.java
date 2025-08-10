package com.example.String;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

//打乱字符串元素
public class StringTest12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串：");
        String str = sc.next();
        char[] arrStr = str.toCharArray();
        for (int i = 0; i < arrStr.length; i++) {
            Random rd = new Random();
            int index = rd.nextInt(arrStr.length);
            char temp = arrStr[index];
            arrStr[index] = arrStr[i];
            arrStr[i] = temp;
        }
        System.out.println("打乱后的字符数组元素："+ Arrays.toString(arrStr));
        String str2 = new String(arrStr);
        System.out.println("打乱后的字符串元素：" + str2);
    }
}
