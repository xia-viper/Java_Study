package com.example.opi;

public class Student2 {
    private String name;
    private int age;
    private String gender;
    //static修饰符，使整个类都共享该对象
    //静态变量也可以称为类变量
    //静态变量在内存中只有一份，所有对象都共享该变量
    public static String teacherName;

    public Student2(){

    }
    public Student2(String name,int age,String gender){
        this.name=name;
        this.age=age;
        this.gender=gender;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public void study(){
        System.out.println(name + "正在学习");
    }

    public void show(){
        System.out.println("我是" + name + "我今年" + age + "岁" + "我是" + gender + "我是" + teacherName);
    }
}
