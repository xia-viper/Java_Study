package com.List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListDome2 {
    public static void main(String[] args) {
        List list = new ArrayList();
        list.add("zhangsan");
        list.add("lisi");
        list.add("wangwu");

        //1.迭代器
        System.out.println("--------迭代器--------");
        Iterator<String> it = list.iterator();
        while(it.hasNext()){
            String s = it.next();
            System.out.println(s);
        }
        System.out.println("--------增强for循环--------");

        //2.增强for循环
        for (Object s : list) {
            System.out.println(s);
        }

        System.out.println("--------lambda表达式--------");

        //3.lambda
        list.forEach(System.out::println);

        //4.普通for循环
        System.out.println("--------普通for循环--------");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        //5.列表迭代器
        //细节：列表迭代器可以在遍历的过程中，添加元素
        System.out.println("--------列表迭代器--------");
        ListIterator<String> it2 = list.listIterator();
        while(it2.hasNext()){
            String s = it2.next();
            if("lisi".equals(s) ){
                it2.add("www");
            }
        }
        System.out.println(list);
    }
}
