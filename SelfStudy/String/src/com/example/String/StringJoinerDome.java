package com.example.String;


import java.util.StringJoiner;

//StringJoiner和StringBuilder一样，也可以看作一个容器，创建内容是可变的
//StringJoiner的方法:add(),length(),toString()
//add()方法:添加元素
//length()方法:获取字符串的长度
//toString()方法:将字符串拼接起来
public class StringJoinerDome {
    public static void main(String[] args) {
        StringJoiner sj = new StringJoiner("-","(",")"); //可以指定间隔符，开始符号，结束符号
        sj.add("1").add("2").add("3");
        System.out.println(sj);
        System.out.println(sj.length());
        System.out.println(sj.toString());
    }
}
