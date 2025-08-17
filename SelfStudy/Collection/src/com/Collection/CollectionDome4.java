package com.Collection;

import java.util.ArrayList;
import java.util.Collection;

//增强for遍历
public class CollectionDome4 {
    public static void main(String[] args) {
        Collection<String> coll = new ArrayList<>();
        coll.add("aaa");
        coll.add("bbb");
        coll.add("ccc");
        coll.add("ddd");
        coll.add("eee");
        //增强for遍历
        //细节：修改增强for遍历中的变量，不会影响集合中的元素
        for (String s : coll) {
            s = "www";
        }
        System.out.println(coll);
    }
}