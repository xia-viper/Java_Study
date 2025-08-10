package com.example.cycle;

import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Random r =  new Random();
        int rd =  r.nextInt(100) + 1;
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("请输入一个数:");
            int n = sc.nextInt();
            if(n == rd){
                System.out.println("恭喜你，猜对了");
            }else if(n > rd){
                System.out.println("猜大了");
            }else{
                System.out.println("猜小了");
            }
        }

    }
}
