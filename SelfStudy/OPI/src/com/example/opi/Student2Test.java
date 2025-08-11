package com.example.opi;

public class Student2Test {
    public static void main(String[] args) {
        Student2 s1 = new Student2();
        s1.setName("张三");
        s1.setAge(18);
        s1.setGender("男生");
        s1.teacherName = "王老师";
        //静态方法可以通过类名调用，也可以通过对象调用
        s1.study();
        s1.show();

        Student2 s2 = new Student2();
        s2.setName("李四");
        s2.setAge(19);
        s2.setGender("男生");
        s2.study();
        s2.show();
    }
}
