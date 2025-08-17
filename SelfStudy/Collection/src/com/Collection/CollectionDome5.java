package com.Collection;

import java.util.ArrayList;
import java.util.Collection;

//lambda表达式遍历
public class CollectionDome5 {
    public static void main(String[] args) {
        Collection<String> coll = new ArrayList<>();
        coll.add("zhangsan");
        coll.add("lisi");
        coll.add("wangwu");

        //lambda表达式遍历
        coll.forEach(System.out::println);
    }
}
