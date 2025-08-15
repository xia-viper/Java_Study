package com.regex.exp;

public class regexDome7 {
    public static void main(String[] args) {
        String str = "我我我我要要学学编编程程";
        //需求：把字符串中连续重复的字符替换为一个
        //(.) 表示把重复内容看成一组
        //\\1 表示第一字符再次出现
        //+  至少一次
        //$1 表示把正则表达式第一组的内容，再拿出来用
        String result = str.replaceAll("(.)\\1+","$1");
        System.out.println(result);
    }
}
