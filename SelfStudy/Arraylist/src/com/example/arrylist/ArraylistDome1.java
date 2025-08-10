package com.example.arrylist;

import java.util.ArrayList;

//集合的长度是可变的，可以根据添加的元素自动扩容
//add()方法：添加元素
//size()方法：获取集合的长度
//get()方法：获取集合中的元素
//remove()方法：删除集合中的元素
//contains()方法：判断集合中是否包含某个元素
//isEmpty()方法：判断集合是否为空
//clear()方法：清空集合
//toArray()方法：将集合转换为数组
public class ArraylistDome1 {
    public static void main(String[] args) {
        //泛型：限定集合中2存储数据的类型
        ArrayList<String> list = new ArrayList<>();

        //添加元素
        list.add("aaa");
        boolean result = list.add("bbb"); //是否添加成功
        list.add("ccc");
        System.out.println(list);
        System.out.println(result);

        //删除元素
        list.remove("bbb");
        System.out.println(list);

        //根据索引进行删除
         String str = list.remove(0);
        System.out.println(str);
        System.out.println(list);

        list.add("hello");
        list.add("java");
        list.set(2,"world");
        System.out.println(list);
        System.out.println(list.size());
        System.out.println("================");
        //实现对集合的遍历;
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
}
