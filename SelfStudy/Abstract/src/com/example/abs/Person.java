package com.example.abs;

// 抽象类:必须被abstract修饰
// 抽象类:不能被实例化
// 抽象类:可以有构造方法
// 抽象类:可以有抽象方法
// 抽象类:可以有非抽象方法
// 抽象类:可以被继承
//抽象类的子类:必须重写所有的抽象方法;要么自身是抽象类
public abstract class Person {
    private String name;
    private int age;

    public abstract void work();

    //抽象类可以有非抽象方法
    public void sleep(){
        System.out.println("sleep");
    }

    //抽象类可以有构造方法
    //作用：当子类创建对象时，给属性初始化
    //注意：抽象类不能实例化，所以抽象类的构造方法是给子类初始化用的
    public Person() {
    }
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
}
