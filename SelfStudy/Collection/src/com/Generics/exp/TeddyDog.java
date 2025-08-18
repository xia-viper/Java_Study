package com.Generics.exp;

public class TeddyDog extends Dog{
    @Override
    public void eat() {
        System.out.println("一只叫做" + getName() + "的" + getAge() + "岁的泰迪吃狗粮,边吃边增");
    }
}
