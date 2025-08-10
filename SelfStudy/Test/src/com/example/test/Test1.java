package com.example.test;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入机票原价：");
        double price = sc.nextDouble();
        System.out.println("请输入当前月份：");
        int month = sc.nextInt();
        System.out.println("请输入当前座位 0 头等舱 1 经济舱");
        int seat = sc.nextInt();
        if(month >= 5 && month <= 10){
            if(seat == 0){
                price = price * 0.9;
            }else if(seat == 1){
                price = price * 0.85;
            }else{
                System.out.println("无当前座位");
            }
        }else if(month >= 1 && month <= 4 || month > 10 && month <= 12){
            if(seat == 0){
                price = price * 0.7;
            }else if(seat == 1){
                price = price * 0.65;
            }else{
                System.out.println("无当前座位");
            }
        }else{
            System.out.println("输入错误");
        }
        System.out.println("当前机票原价为：" + price);
    }
}
