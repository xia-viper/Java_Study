package com.example.String;

public class StringCompareDome1 {
    //字符串的比较
    public static void main(String[] args) {
        //直接赋值方式创建字符串
        String s1 = "abc";
        String s2 = "abc";
        //基本数据类型比较的是数据值
        System.out.println(s1 == s2);

        //使用new的方法字符串比较的是地址值
        String s3 = new String("abc");
        String s4 = new String("abc");
        System.out.println(s3 == s4);
        System.out.println(s2 == s4);
    }
}
