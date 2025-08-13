package com.objects.exp;

import java.util.Objects;

public class objsDome1 {
    public static void main(String[] args) {
        Student s1 = null;
        Student s2 = new Student("张三", 18);
        boolean result = Objects.equals(s1,s2);
        //细节：1.方法的底层会判断s1是否为null，如果为null，直接返回false
        //2.如果s1不为null，那么就利用s1再次调用equals方法
        //3.如果没有重写，比较地址值
        //4.如果重写了，比较属性值
        System.out.println(result);  //false
        System.out.println("-----------------");

        Student s3 = new Student();
        Student s4 = null;
        //1.判断是否为null
        System.out.println(Objects.isNull(s3));//false
        System.out.println(Objects.isNull(s4));//true
        System.out.println("-----------------");
        //2.判断是否不为null
        System.out.println(Objects.nonNull(s3));//true
        System.out.println(Objects.nonNull(s4));//false
    }
}
