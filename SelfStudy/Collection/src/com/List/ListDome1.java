package com.List;

import java.util.ArrayList;
import java.util.List;

public class ListDome1 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");
        System.out.println(list);

        //void add(int index, E element)  在指定位置添加元素
        list.add(1,"www");
        System.out.println(list);

        //E remove(int index)  删除指定位置的元素
        list.remove(1);
        System.out.println(list);

        //E get(int index)  获取指定位置的元素
        System.out.println(list.get(1));

        //void set(int index, E element)  修改指定位置的元素
        list.set(1,"eee");
        System.out.println(list);

        //int size()  获取集合的大小
        System.out.println(list.size());
    }
}
