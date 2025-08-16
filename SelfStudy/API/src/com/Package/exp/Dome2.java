package com.Package.exp;

public class Dome2 {
    public static void main(String[] args) {
        Integer i1 = new Integer(1);
        Integer i2 = new Integer(2);
        //拆箱：调用intValue方法，将Integer对象转换为int类型
        int result = i1.intValue() + i2.intValue();
        //装箱：将int类型转换为Integer对象
        Integer i3 = new Integer(result);
        System.out.println(result);
        System.out.println(i3);
    }
}