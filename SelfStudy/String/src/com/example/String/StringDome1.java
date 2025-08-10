package com.example.String;

public class StringDome1 {
    //字符串一旦创建，内容不能被改变
    public static void main(String[] args) {
        //直接赋值方式创建字符串
        String s1 = "abc";
        System.out.println(s1);
       //使用new的方式获取字符串对象
        String s2 = new String("drink beer");
        System.out.println("@" + s2 + "?");
        //使用字符数组创建字符串对象
        char[] arr = {'a','b','c','d'};
        String s3 = new String(arr);
        System.out.println(s3);
        //使用字符数组创建字符串对象,指定范围
        String s4 = new String(arr,1,2);
        System.out.println(s4);
    }
}
