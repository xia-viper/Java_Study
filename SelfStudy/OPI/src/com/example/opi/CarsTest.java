package com.example.opi;

import java.util.Scanner;

public class CarsTest {
    public static void main(String[] args) {
        Cars[] arr = new Cars[3];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            //对象要创建在循环内部
            Cars c = new Cars();
            System.out.println("请输入汽车品牌：");
            String brand = sc.next();
            c.setBrand(brand);
            System.out.println("请输入汽车价格：");
            double price = sc.nextDouble();
            c.setPrice(price);
            System.out.println("请输入汽车颜色：");
            String color = sc.next();
            c.setColor(color);
            arr[i] = c;
        }
        for (int i = 0; i < arr.length; i++) {
            Cars c = arr[i];
            System.out.println(c.getBrand() + "," + c.getPrice() + "," + c.getColor());
        }
    }
}
