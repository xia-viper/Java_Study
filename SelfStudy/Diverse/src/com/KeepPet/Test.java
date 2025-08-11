package com.KeepPet;

public class Test {
    public static void main(String[] args) {
        Person p = new Person();
        p.setName("老王");
        p.setAge(55);
        Dog d = new Dog("黄色",2);
        p.KeepPet(d,"骨头");
        System.out.println("-----------");
        Person p2 = new Person("小刘",28);
        Cat c = new Cat("花色",1);
        p2.KeepPet(c,"鱼干");

    }
}
