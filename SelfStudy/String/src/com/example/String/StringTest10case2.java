package com.example.String;

import java.util.Scanner;

public class StringTest10case2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str;
        while(true){
            System.out.println("请输入一个字符串：");
            str = sc.next();
            boolean flag = checkStr(str);
            if(flag){
                break;
            }else{
                System.out.println("输入的字符串有误,请重新输入");
                continue;
            }
        }
        StringBuilder sb  = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            String s = changeLuoma(c);
            sb.append(s);
        }
        System.out.println(sb.toString());
    }

    //把数字转换为罗马数字
    public static String changeLuoma(char num){
        String str;
        switch(num){
            case '0' ->   str = "";
            case '1' -> str = "Ⅰ";
            case '2' -> str = "Ⅱ";
            case '3' -> str = "Ⅲ";
            case '4' -> str = "Ⅳ";
            case '5' -> str = "Ⅴ";
            case '6' -> str = "Ⅵ";
            case '7' -> str = "Ⅶ";
            case '8' -> str = "Ⅷ";
            case '9' -> str = "Ⅸ";
            default -> str = "";
        }
        return str;
    }

    //检查字符串长度或者内容是否符合要求
    public static boolean checkStr(String str){
        if(str.length() > 9){
            return false;
        }else{
            for (int i = 0; i < str.length(); i++) {
                char c = str.charAt(i);
                if(c < '0' || c > '9'){
                    return false;
                }
            }
            return true;
        }
    }
}
