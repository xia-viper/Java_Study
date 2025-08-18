package com.tree.exp;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetDome1 {
    public static void main(String[] args) {
        //存储整数并排序
        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(10);
        ts.add(5);
        ts.add(2);
        ts.add(17);
        ts.add(1);
        System.out.println(ts);  //[1, 2, 5, 10, 17] 默认升序

        //遍历集合
        System.out.println("使用迭代器遍历");
        Iterator<Integer> it = ts.iterator();
        while(it.hasNext()){
            Integer i = it.next();
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("使用增强for循环遍历");
        //使用增强for循环遍历
        for(Integer i : ts){
            System.out.print(i + "");
        }
        System.out.println();
       //使用lambda表达式遍历
        System.out.println("使用lambda表达式遍历");
        ts.forEach(i-> System.out.print(i + " "));
    }
}
