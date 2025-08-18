package com.Set.exp;

import java.util.LinkedHashSet;

public class LinkedHashSetDome1 {
    public static void main(String[] args) {
        Student s1 = new Student("zhangsan", 18);
        Student s2 = new Student("lisi", 23);
        Student s3 = new Student("wangwu", 27);
        Student s4 = new Student("lisi", 23);

        LinkedHashSet<Student> set = new LinkedHashSet<Student>();
        System.out.println(set.add(s1));
        System.out.println(set.add(s2));
        System.out.println(set.add(s3));
        System.out.println(set.add(s4));
        System.out.println(set);
    }
}
