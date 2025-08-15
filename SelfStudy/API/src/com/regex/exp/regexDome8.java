package com.regex.exp;

public class regexDome8 {
    public static void main(String[] args) {
        //非捕获分组:分组之后不再需要本组数据，仅仅把数据括起来
        String regex = "[1-9]\\d{16}(?:\\d|X|x)";
        String result = "12345678901234567X".replaceAll(regex,"$1");
        System.out.println(result);
    }
}
