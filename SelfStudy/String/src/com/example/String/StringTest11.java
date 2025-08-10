package com.example.String;

public class StringTest11 {
    public static void main(String[] args) {
        String strA = "abcde";
        String strB = "deabc";
        String rotate = rotate(strA);
        strA = rotate(strA);
        boolean result = check(strA, strB);
        System.out.println(result);
    }

    //作用：检查字符串是否旋转后相等
    //参数：要检查的字符串
    //返回值：true/false
    public static boolean check(String strA, String strB){
        for (int i = 0; i < strA.length(); i++) {
            if(strA.equals(strB)){
                return true;
            }
        }
        return false;
    }
    //作用：旋转字符串，把左侧字符移动到右侧
    //参数：要旋转的字符串
    //返回值：旋转后的字符串
    public static String rotate(String str){
        char first = str.charAt(0);
        String end = str.substring(1,str.length());
        return end + first;
    }
}
