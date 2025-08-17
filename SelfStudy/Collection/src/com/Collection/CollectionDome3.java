package com.Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionDome3 {
    public static void main(String[] args) {
        Collection<String> coll = new ArrayList<>();
        coll.add("aaa");
        coll.add("bbb");
        coll.add("ccc");
        coll.add("ddd");
        coll.add("eee");
        Iterator<String> it = coll.iterator();
        //利用循环不断获取集合里的元素
        //hasNext()判断是否有元素可以获取
        while (it.hasNext()) {
            //next()获取元素，并移动指针
            String str = it.next();
        }
        System.out.println(coll);
    }
}


