package com.Set.exp;

import java.util.Objects;

public class Student implements Comparable<Student> {
    private String name;
    private int age;

    public Student() {
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {

    }
    //toString方法
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return age == student.age && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    @Override
    public int compareTo(Student o) {
        System.out.println("----------------");
        //this表示要添加的元素
        //o表示已经在红黑树存在的元素
        //返回值：
        //正数：this>o ，当前要添加的元素大于已经存在的元素，存右边
        //负数：this<o  ,当前要添加的元素小于已经存在的元素，存左边
        //零：this=o  ,当前要添加的元素等于已经存在的元素，不存
        System.out.println("this="+this);
        System.out.println("o="+o);
        //指定排序规则,按照年龄排序
        return this.getAge()- o.getAge();
    }
}
