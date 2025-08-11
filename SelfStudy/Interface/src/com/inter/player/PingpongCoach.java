package com.inter.player;

public class PingpongCoach extends Coach implements SayEnglish {
    public PingpongCoach() {
        super();
    }
    public PingpongCoach(String name, int age) {
        super(name, age);
    }
    @Override
    public void teach(){
        System.out.println("我是乒乓球教练，在教乒乓球");
    }
    @Override
    public void speakEnglish(){
        System.out.println("我是乒乓球教练，会说英语");
    }
}
