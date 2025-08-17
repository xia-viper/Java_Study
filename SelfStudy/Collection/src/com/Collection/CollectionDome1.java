package com.Collection;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionDome1 {
    public static void main(String[] args) {
        Collection<String> coll = new ArrayList<>();
        //添加元素
        //返回值boolean，只要往list中添加了元素，就返回true
        //如果往Set中添加重复元素，就返回false
        coll.add("hello");
        coll.add("world");
        System.out.println(coll);
        //清空集合
//        coll.clear();
//        System.out.println(coll);
        //删除元素
        //返回值boolean，删除成功返回true，删除失败返回false，删除的元素不存在也返回false
        coll.remove("hello");
        System.out.println(coll);

        //判断是否包含元素
        //返回值boolean，包含返回true，不包含返回false
        boolean b = coll.contains("hello");
        System.out.println(b);

        //判断是否为空
        //返回值boolean，为空返回true，不为空返回false
        boolean empty = coll.isEmpty();
        System.out.println(empty);

        //获取集合的大小
        //返回值int，集合的大小
        int size = coll.size();
        System.out.println(size);
    }
}
