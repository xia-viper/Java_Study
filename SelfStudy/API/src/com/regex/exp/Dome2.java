package com.regex.exp;

public class Dome2 {
    public static void main(String[] args) {
        // \ 表示转义字符 改变原本那个字符的含义
        System.out.println("\""); // 此时的\表示转义字符，改变后面哪个双引号的原本含义
//        System.out.println("a".matches("\\d"));
        // \\  表示一个普通的\

        //\\d  表示一个普通的数字
        System.out.println("你".matches(".."));//false
        System.out.println("3".matches("\\d"));//true
        System.out.println("333".matches("\\d\\d\\d"));//true
        System.out.println("----------------------------------");
        //\\w  表示一个普通的字母、数字、下划线
        System.out.println("a".matches("\\w"));//true
        System.out.println("z".matches("\\w"));//true
        System.out.println("A".matches("\\w"));//true
        System.out.println("0".matches("\\w"));//true
        System.out.println("_".matches("\\w"));//true
        System.out.println("你".matches("\\w"));//false
        //\\W  表示一个普通的字母、数字、下划线以外的字符
        System.out.println("你".matches("\\W"));//true
        System.out.println("3".matches("\\W"));//true
        System.out.println("333".matches("\\W\\W\\W"));//true

        System.out.println("-------------------------------------");
        System.out.println("2442fsfss".matches("\\w{6,}"));
        System.out.println("24s".matches("\\w{6,}"));//false
        System.out.println("23DF".matches("[a-zA-Z0-9]{4}"));//true
        System.out.println("23dF".matches("[\\w&&[^_]]{4}"));//true
        System.out.println("23_d".matches("[\\w&&[^_]]{4}"));//false

    }
}
