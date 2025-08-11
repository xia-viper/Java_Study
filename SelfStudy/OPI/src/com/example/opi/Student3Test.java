package com.example.opi;

import java.util.ArrayList;

public class Student3Test {
    public static void main(String[] args) {
        //船舰一个集合，存储学生对象
        ArrayList<Student3> list = new ArrayList<>();
        Student3 stu1 = new Student3("zhangsan",18,"male");
        Student3 stu2 = new Student3("lisi",28,"female");
        Student3 stu3 = new Student3("wangwu",19,"male");

        list.add(stu1);
        list.add(stu2);
        list.add(stu3);

        int maxAge = Student3Util.getMaxAge(list);
        System.out.println("最大年龄为：" + maxAge);
    }
}
