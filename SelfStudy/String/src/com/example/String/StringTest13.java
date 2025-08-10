package com.example.String;

import java.util.Random;

//生成一个五位的验证码，有四位字母，一位数字，且数字位置随意
public class StringTest13 {
    public static void main(String[] args) {
        char[] chs = new char[52];
        for (int i = 0; i < chs.length; i++) {
            if(i < 26){
                chs[i] = (char)('a' + i);
            }else{
                chs[i] = (char)('A' + i - 26);
            }
        }
        String str1 = "";
        Random rand = new Random();
        for (int i = 0; i < 4; i++) {
            int newIndex = rand.nextInt(chs.length);
            str1 = str1 + chs[newIndex];
        }
        int num = rand.nextInt(10);
        //得到一个末尾是数字的验证码
        String result = str1 + num;
        System.out.println(result);
        //将验证码转换为字符数组
        char[] arr = result.toCharArray();
        //打乱验证码
        for (int i = 0; i < arr.length; i++) {
            int index = rand.nextInt(arr.length);
            char temp = arr[index];
            arr[index] = arr[i];
            arr[i] = temp;
        }
        //将打乱后的字符数组转换为字符串
        String endResult = new String(arr);
        System.out.println(endResult);
    }
}
