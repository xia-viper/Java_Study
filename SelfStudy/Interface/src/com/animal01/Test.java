package com.animal01;

public class Test {
    public static void main(String[] args) {
        Frog f = new Frog("小绿",1);
        f.eat();
        f.swim();
        Dog d = new Dog("小白",2);
        d.eat();
        d.swim();
        Rabbit r = new Rabbit("小玉",2);
        r.eat();
    }
}
