package com.regex.exp;

public class regexDome5 {
    public static void main(String[] args) {
        String s = "小诗诗qwertyuio小丹丹xsghshbschjk小惠惠";
        //把字符串中的所有的字母都替换为VS
        String result = s.replaceAll("[\\w&&[^_]]+","VS");
        System.out.println(result);

        //把字符串的三个姓名切割出来
        String[] arr = s.split("[\\w&&[^_]]+");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
