package com.Package.exp;

public class Dome1 {
    public static void main(String[] args) {
        //JDK1.5之前的装箱和拆箱
        Integer i1 = new Integer(10);
        Integer i2 = new Integer("10");
        System.out.println(i1);
        System.out.println(i2);
        System.out.println("---------------------");
        //利用静态方法获取Integer对象
        Integer i3 = Integer.valueOf("1223");
        Integer i4 = Integer.valueOf("1223");
        Integer i5 = Integer.valueOf("1223", 8); //8进制
        System.out.println(i3);
        System.out.println(i4);
        System.out.println(i5);
        System.out.println("---------------------");
        //区别
        Integer i6 = Integer.valueOf(127);
        Integer i7 = Integer.valueOf(127);
        System.out.println(i6 == i7); //true

        Integer i8 =  new Integer(128);
        Integer i9 = new Integer(128);
        System.out.println(i8 == i9);
    }
}