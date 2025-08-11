package com.animal;

public class Test {
    public static void main(String[] args) {
        Frog f = new Frog("青蛙王子",1);
        System.out.println(f.getName()+","+f.getAge());
        f.eat();
        f.drink();
        System.out.println("----------------");
        Sheep s = new Sheep("懒羊羊",2);
        System.out.println(s.getName()+","+s.getAge());
        s.eat();
        s.drink();
        System.out.println("---------------");
        Dog d = new Dog("来福",3);
        System.out.println(d.getName()+","+d.getAge());
        d.eat();
        d.drink();
    }
}
