package com.example.String;

import java.util.Scanner;

public class StringTest10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str ;
        while(true){
            System.out.println("请输入一段字符串：");
            str = sc.next();
            boolean flag = checkStr(str);
            if(flag){
                break;
            }else{
                System.out.println("当前的字符串不符合规则，请重新输入");
                continue;
            }
        }
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int number = c - '0';
            String s = changeLuoma(number);
            System.out.print(s);
        }

    }

    public static String changeLuoma(int number){
        String[] arr = {"","Ⅰ","Ⅱ","Ⅲ","Ⅳ","Ⅴ","Ⅵ","Ⅶ","Ⅷ","Ⅸ"};
        return arr[number];
    }
    public static boolean checkStr(String str){
        if(str.length() > 9){
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if(c <'0' || c >'9'){
                return false;
            }
        }
        return true;
    }
}
