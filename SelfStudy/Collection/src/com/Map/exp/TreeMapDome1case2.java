package com.Map.exp;

import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapDome1case2 {
    public static void main(String[] args) {
        //创建对象时，加入比较器
        TreeMap<Integer, String> tm = new TreeMap<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1;  //降序
            }
        });
        tm.put(1,"奥利奥");
        tm.put(2,"可乐");
        tm.put(3,"雪碧");
        tm.put(4,"芬达");
        tm.put(5,"青岛");
        System.out.println(tm);
    }
}
