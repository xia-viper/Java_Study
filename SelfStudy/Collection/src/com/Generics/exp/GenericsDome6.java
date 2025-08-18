package com.Generics.exp;

import java.util.ArrayList;

public class GenericsDome6 {
    public static void main(String[] args) {
        ArrayList<Ye2> list1 = new ArrayList<>();
        ArrayList<Fu2> list2 = new ArrayList<>();
        ArrayList<Zi2> list3 = new ArrayList<>();
        ArrayList<Student2> list4 = new ArrayList<>();

        //method()可以接收任意类型的数据
        method(list1);
        method(list2);
        method(list3);
//        method(list4); //报错
    }

    //泛型的通配符： ？
    //？ extends E: 传递的是E或者是E的子类
    //？ super E: 表示传递的类型是E或者是E的父类
    public static void method(ArrayList<? extends Ye2> list){

    }
}
class Ye2{}
class Fu2 extends Ye2{}
class Zi2 extends Fu2{}
class Student2{}
