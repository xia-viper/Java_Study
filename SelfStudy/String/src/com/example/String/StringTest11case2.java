package com.example.String;

public class StringTest11case2 {
    public static void main(String[] args) {
        String strA = "abcde";
        String strB = "deabc";
        boolean result = check(strA, strB);
        System.out.println(result);
    }

    //case：利用字符数组移动元素
    public static String rotate(String str){
        char[] arrA = str.toCharArray();
        char first = arrA[0];
        //i的索引改为1，原因是首元素被移动到最右侧
        for (int i = 1; i < str.length(); i++) {
            arrA[i - 1] = arrA[i];
        }
        arrA[arrA.length - 1] = first;
        String result = new String(arrA);
        return result;
    }
    //作用：检查字符串是否旋转后相等
    //参数：要检查的字符串
    //返回值：true/false
    public static boolean check(String strA, String strB){
        for (int i = 0; i < strA.length(); i++) {
            strA = rotate(strA);
            if(strA.equals(strB)){
                return true;
            }
        }
        return false;
    }
}
