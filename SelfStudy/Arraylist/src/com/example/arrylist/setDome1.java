package com.example.arrylist;

import java.util.HashSet;
import java.util.Set;

//集合的长度是可变的，可以根据添加的元素自动扩容
public class setDome1 {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set.add("hello");
        set.add("world");
        set.add("java");
        //集合不允许添加重复元素
        set.add("hello");
        System.out.println(set);
    }
}
