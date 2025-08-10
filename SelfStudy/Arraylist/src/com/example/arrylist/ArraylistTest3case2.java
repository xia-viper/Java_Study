package com.example.arrylist;

import java.util.ArrayList;
import java.util.Scanner;

//需求：键盘录入3个学生信息，存储到集合中，并遍历集合
public class ArraylistTest3case2 {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        //此处循环的截止条件不可以使用size()方法，因为集合的长度是可变的
        for (int i = 0; i < 3; i++) {
            //创建学生对象需要写在循环里面
            Student s = new Student();
            System.out.println("请输入学生姓名：");
            String name = sc.next();
            System.out.println("请输入学生年龄：");
            int age = sc.nextInt();
            //将name,age赋值给学生对象
            s.setName(name);
            s.setAge(age);
            //将学生对象添加到集合中
            list.add(s);
        }
        for(int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            System.out.println(s.getName() + "的年龄是：" + s.getAge());
        }
    }
}
