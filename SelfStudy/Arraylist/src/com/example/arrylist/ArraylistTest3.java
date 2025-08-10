package com.example.arrylist;

import java.util.ArrayList;

public class ArraylistTest3 {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        //创建学生对象
        Student s1 = new Student("张三",24);
        Student s2 = new Student("李四",25);
        Student s3 = new Student("王五",21);
        //添加学生对象
        list.add(s1);
        list.add(s2);
        list.add(s3);

        for (int i = 0; i < list.size(); i++) {
            Student sd = list.get(i);
            System.out.println(sd.getName() + " " + sd.getAge());
        }
    }
}
