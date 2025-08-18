package com.tree.exp;

import com.Set.exp.Student;

import java.util.TreeSet;

public class TreeDome2 {
    public static void main(String[] args) {
        Student s1 = new Student("zhangsan",23);
        Student s2 =new Student("lisi",24);
        Student s3 = new Student("wangwu",26);
        Student s4 = new Student("zhaoliu",22);

        TreeSet<Student> ts = new TreeSet<Student>();
        //添加元素
        ts.add(s1);
        ts.add(s2);
        ts.add(s3);
        ts.add(s4);
        //遍历集合
        System.out.println(ts);//报错   必修要在Student类中重写toString方法
    }
}
