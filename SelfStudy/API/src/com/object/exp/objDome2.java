package com.object.exp;


public class objDome2 {
    //测试equals方法
    //如果没有重写equals方法，默认比较的是地址值
    //如果重写了equals方法，比较的是对象的属性值
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        boolean flag = s1.equals(s2); //两个new出来的对象，默认地址值不同，所以返回false
        System.out.println(flag); //false


    }
}
