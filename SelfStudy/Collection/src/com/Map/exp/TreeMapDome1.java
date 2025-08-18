package com.Map.exp;

import java.util.TreeMap;

public class TreeMapDome1 {
    public static void main(String[] args) {
        TreeMap<Integer,String> tm = new TreeMap<>();

        tm.put(1,"奥利奥");
        tm.put(2,"可乐");
        tm.put(3,"雪碧");
        tm.put(4,"芬达");
        tm.put(5,"青岛");

        System.out.println(tm);  //默认按照键的升序排列
    }
}
