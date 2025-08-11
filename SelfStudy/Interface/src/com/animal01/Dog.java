package com.animal01;

public class Dog extends Animal implements Swim{
    public Dog() {
    }
    public Dog(String name, int age) {
        super(name, age);
    }
    @Override
    public void eat() {
        System.out.println(getAge()+"岁的小狗"+getName()+"在吃骨头");
    }
    @Override
    public void swim() {
        System.out.println(getAge()+"岁的小狗"+getName()+"在狗刨");
    }
}
