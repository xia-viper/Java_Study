package com.Set.exp;

import java.util.HashSet;

public class StudentTest {
    public static void main(String[] args) {
        Student s1 = new Student("zhangsan", 18);
        Student s2 = new Student("lisi", 23);
        Student s3 = new Student("wangwu", 27);
        Student s4 = new Student("zhaoliu", 32);

        HashSet<Student>  hs = new HashSet<>();
        //添加元素`
        hs.add(s1);
        hs.add(s2);
        hs.add(s3);
        hs.add(s4);

        System.out.println(hs);


    }
}