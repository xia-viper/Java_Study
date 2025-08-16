package com.Package.exp;

public class Dome3 {
    public static void main(String[] args) {
        //自动装箱：将int类型转换为Integer对象
        Integer i1 = 10;

        Integer i2 = new Integer(11);
        //自动拆箱：将Integer对象转换为int类型
        int i = i2;
        System.out.println(i);
    }
}
