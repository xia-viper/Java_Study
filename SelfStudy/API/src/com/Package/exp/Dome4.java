package com.Package.exp;

public class Dome4 {
    public static void main(String[] args) {
        //得二进制
        String str1 = Integer.toBinaryString(100);
        System.out.println(str1);

        //得十六进制
        String str2 = Integer.toHexString(100);
        System.out.println(str2);

        //得八进制
        String str3 = Integer.toOctalString(100);
        System.out.println(str3);

        //将字符串转化为int类型
        int i = Integer.parseInt("123");  //字符串只能是数字
        System.out.println(i + 1); //124
        //细节:8种包装类，出来Character都有对应的parseXXX()方法,进行类型转换
    }
}
