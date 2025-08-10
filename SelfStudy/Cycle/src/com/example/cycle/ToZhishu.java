package com.example.cycle;

import java.util.Scanner;

public class ToZhishu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数:");
        boolean flag = true;
        int n = sc.nextInt();
        for(int i = 2; i<n ;i++){
            if(n % i == 0){
                flag = false;
                break;
            }
        }
        if(flag){
            System.out.println(n+"是质数");
        }else{
            System.out.println(n+"不是质数");
        }
    }
}
