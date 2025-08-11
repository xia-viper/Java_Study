package com.inter.player;

public abstract class Coach extends Person{
    public Coach() {
        super();
    }
    public Coach(String name, Integer age) {
        super(name, age);
    }

    public abstract void teach();
}
