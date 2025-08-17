package com.Generics.exp;

import java.util.ArrayList;
import java.util.Iterator;

public class GenericsDome1 {
    public static void main(String[] args) {
        ArrayList list = new ArrayList();
        //在没有泛型的情况下，集合可以存储任意类型的元素
        //弊端：集合可以存储任意类型的元素，导致类型转换异常
        list.add("aaa");
        list.add(123);
        list.add(new Student("张三",18));

        Iterator it = list.iterator();
        while (it.hasNext()) {
            //多态的弊端：不能使用子类的特有方法
            Object obj = it.next();
            System.out.println(obj);
        }
    }
}
