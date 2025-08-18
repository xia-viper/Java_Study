package com.Set.exp;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetDome1 {
    public static void main(String[] args) {
        Set<String> s =new HashSet<>();
        boolean r1 = s.add("a");
        boolean r2 = s.add("b");
        boolean r3 = s.add("a");  //false  set集合不允许重复
        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);
        System.out.println(s);
        s.add("c");

        //set集合的遍历
        //1.使用迭代器遍历
        System.out.println("迭代器遍历");
        Iterator<String> it = s.iterator();
        while(it.hasNext()){
            String str = it.next();
            System.out.println(str);
        }

        //2.使用增强for循环遍历
        System.out.println("增强for循环遍历");
        for (String str : s) {
            System.out.println(str);
        }

        //lambda表达式遍历
        System.out.println("lambda表达式遍历");
        s.forEach(str-> System.out.println(str));
    }
}
