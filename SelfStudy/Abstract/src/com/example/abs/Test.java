package com.example.abs;

public class Test {
    public static void main(String[] args) {
//        Person p = new Person(); //抽象类不能实例化
        Student s = new Student("zahngsan",23);
        System.out.println(s.getName() + "," + s.getAge());
    }
}
