package com.Package.exp;

import java.util.ArrayList;
import java.util.Scanner;

//需求：键盘录入一些1-100之间的整数，和为200时，程序结束
public class Test1 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入一个数字：");
            String number = sc.nextLine();
            int i = Integer.parseInt(number);
            if (i < 1 || i > 100) {
                System.out.println("输入的数字不在1-100之间");
                continue;
            }
            //将数据添加到集合中
            list.add(i);
            int sum = getSum(list);
            if(sum > 200){
                System.out.println("集合中元素的和满足要求");
                break;
            }
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
    }

    public static int getSum(ArrayList<Integer> list) {
        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            int num = list.get(i);
            sum += num;
        }
        return sum;
    }
}