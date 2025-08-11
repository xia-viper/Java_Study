package com.KeepPet;

public class Dog extends Animal{
    public Dog(){

    }
    public Dog (String color, int age) {
        super(color, age);
    }
    @Override
    public void eat(String something) {
        System.out.println(getAge() + "岁" + getColor()+"的狗在吃" + something);
    }
    public void lookHome(){
        System.out.println("狗在看家");
    }
}
