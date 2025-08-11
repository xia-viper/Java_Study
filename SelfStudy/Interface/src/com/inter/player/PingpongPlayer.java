package com.inter.player;

public class PingpongPlayer extends Player implements SayEnglish {
    public PingpongPlayer() {
        super();
    }
    public PingpongPlayer(String name, int age) {
        super(name, age);
    }
    @Override
    public void study(){
        System.out.println("我是乒乓球运动员，在学习乒乓球");
    }
    @Override
    public void speakEnglish(){
        System.out.println("我是乒乓球运动员，会说英语");
    }

}
