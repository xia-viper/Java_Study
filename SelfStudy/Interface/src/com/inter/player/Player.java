package com.inter.player;

public abstract class Player extends Person {
    public Player() {
        super();
    }

    public Player(String name, int age) {
        super(name, age);
    }

    public abstract void study();
}
