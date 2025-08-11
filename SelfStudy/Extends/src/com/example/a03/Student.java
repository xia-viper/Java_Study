package com.example.a03;

public class Student extends Person{
    public Student(){
        //调用父类的无参构造方法
        super();
        System.out.println("子类的无参构造");
    }
    public Student(String name, int age) {
        super(name, age);
    }


}
