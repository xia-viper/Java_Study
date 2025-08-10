package com.example.cycle;

import java.util.Scanner;

public class ToReminders {
    public static void main(String[] args) {
        // 求商和余数,在不使用乘法，模运算，除法的情况下
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入被除数：");
        int dividend =  sc.nextInt();
        System.out.println("请输入除数：");
        int divisor = sc.nextInt();
        int count = 0;
        while(dividend >= divisor){
            dividend = dividend - divisor;
            count++;
        }
        System.out.println("商为" + count);
        System.out.println("余数为" + dividend);
    }
}
