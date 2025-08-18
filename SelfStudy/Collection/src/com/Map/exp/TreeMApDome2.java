package com.Map.exp;

import java.util.TreeMap;

public class TreeMApDome2 {
    public static void main(String[] args) {
        TreeMap<Student, String> tm = new TreeMap<>();

        Student s1 = new Student("zhangsan",23);
        Student s2 = new Student("lisi",18);
        Student s3 = new Student("wangwu",22);

        tm.put(s1,"天津");
        tm.put(s2,"北京");
        tm.put(s3,"上海");
        System.out.println(tm);
    }
}
