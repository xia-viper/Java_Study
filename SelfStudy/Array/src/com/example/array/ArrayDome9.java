package com.example.array;

import java.util.Random;

//生成一个五位的验证码，前四位是字母，最后一位是数字
public class ArrayDome9 {
    public static void main(String[] args) {
        char[] chs = new char[52];
        for (int i = 0; i < chs.length; i++) {
            if(i < 26){
                chs[i] = (char)(i + 97);
            }else{
                chs[i] = (char)(65 + i - 26);
            }
        }
//        for (int i = 0; i < chs.length; i++) {
//            System.out.print(chs[i] + " ");
//        }
        String result = "";
        Random rand = new Random();
        for (int i = 0; i < 4; i++) {
            int index = rand.nextInt(chs.length);
            result += chs[index];
        }
        int number = rand.nextInt(10);
        result = result + number;
        System.out.println(result);
    }
}
