package com.example.String;


//给你一字符串，返回最后一个单词的长度，遇到空格就终止
public class StringTest15 {
    public static void main(String[] args) {
        String str1 = "Hello World";
        String str2 = "boys and girls";
        int result1 = getLastWord(str1);
        System.out.println(str1 + "最后一个单词的长度为：" + result1);
        System.out.println("=========================");
        int result2 = getLastWord(str2);
        System.out.println(str2 + "最后一个单词的长度为：" + result2);
    }

    //倒着遍历，直到遇到空格终止
    public static int getLastWord(String str){
        int count = 0;
        for (int i = str.length() - 1; i > 0; i--) {
            if(str.charAt(i) == ' '){
                break;
            }
            count++;
        }
        return count;
    }
}
