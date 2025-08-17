package com.Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

//集合的遍历
public class CollectionDome2 {
    public static void main(String[] args) {
        //迭代器遍历
        Collection<String> coll = new ArrayList<>();
        coll.add("aaa");
        coll.add("bbb");
        coll.add("ccc");
        coll.add("ddd");
        Iterator<String> it = coll.iterator();
        //利用循环不断获取集合里的元素
        //hasNext()判断是否有元素可以获取
        while (it.hasNext()) {
            //next()获取元素，并移动指针
            String str = it.next();
            System.out.println(str);
        }
        System.out.println(it.next());//NoSuchElementException
        //迭代器遍历完成后，指针指向最后一个元素，再次调用next()方法会抛出NoSuchElementException异常
        //如果要再次遍历，需要重新获取迭代器
        Iterator<String> it2 = coll.iterator();
        while (it2.hasNext()) {
            String str = it2.next();
            System.out.println(str);
        }
    }
}