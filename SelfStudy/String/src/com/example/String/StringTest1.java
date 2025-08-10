package com.example.String;

import java.util.Scanner;

public class StringTest1 {
    public static void main(String[] args) {
        String rightUsername = "xcx071223474";
        String rightPassword = "8888abc";
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            System.out.println("请输入用户名：");
            String username = sc.next();
            System.out.println("请输入密码：");
            String password = sc.next();
            if(username.equals(rightUsername) && password.equals(rightPassword)){
                System.out.println("用户登录成功");
                break;
            }else{
                if(i == 2){
                    System.out.println("登录失败,3次机会都用完了,程序退出！");
                }
                System.out.println("登录失败,用户名或密码有误！你还有" +(2 - i) + "次机会");
            }
        }
    }
}
