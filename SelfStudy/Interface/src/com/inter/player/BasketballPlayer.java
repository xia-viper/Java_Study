package com.inter.player;

public class BasketballPlayer extends Player {
    public BasketballPlayer() {
        super();
    }
    public BasketballPlayer(String name, int age) {
        super(name, age);
    }
    @Override
    public void study(){
        System.out.println("我是篮球运动员，在学习篮球");
    }
}
