package com.example.cycle;

import java.util.Scanner;

public class ToRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数：");
        int n = sc.nextInt();
        for(int i = 1; i <= n;i++){
            if(i * i == n){
                System.out.println(i+"是"+n+"的平方根");
                break;
            }else if(i * i > n){
                System.out.println((i - 1)+"是"+n+"的平方根的整数部分");
                break;
            }
        }
    }
}
