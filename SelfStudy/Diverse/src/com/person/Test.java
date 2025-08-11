package com.person;

public class Test {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("zahngsan");
        s.setAge(18);
        Teacher t = new Teacher();
        t.setName("lisi");
        t.setAge(30);
        Administrator a = new Administrator();
        a.setName("wangwu");
        a.setAge(40);
        register(s);
        register(t);
        register(a);
    }

    //这个方法能接受老师，学生，管理员
    //只能把参数写成三个类的父类
    public static void register(Person p){
        p.show();
    }
}
