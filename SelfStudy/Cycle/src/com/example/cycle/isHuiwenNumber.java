package com.example.cycle;

import java.util.Scanner;

public class isHuiwenNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数：");
        int n = sc.nextInt();
        int x = n;
        int y = 0;
        while(n != 0){
            int ge = n % 10;
            n = n / 10;
            y = y * 10 + ge;
        }
        if(y == x){
            System.out.println(x+"是回文数");
        }else{
            System.out.println(x+"不是回文数");
        }
    }
}
