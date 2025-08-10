package com.example.methods;

public class MethodDome3 {
    public static void getPerimeter(int length, int width) {
        int perimeter =(length + width) * 2;
        System.out.println("周长为：" + perimeter);
    }
    public static void getArea(int length, int width) {
        int area =length * width;
        System.out.println("面积为：" + area);
    }
    public static void main(String[] args) {
        getPerimeter(10, 20);
        getArea(10, 20);
    }
}
